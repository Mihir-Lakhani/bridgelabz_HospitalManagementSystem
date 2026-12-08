/*
 * Handles creating, finding, changing, and deleting patients.
 */

package com.example.HospitalManagementSystem.service;

import com.example.HospitalManagementSystem.dto.PatientRequestDto;
import com.example.HospitalManagementSystem.dto.PatientResponseDto;
import com.example.HospitalManagementSystem.dto.mapping.PatientRequestDtoToPatient;
import com.example.HospitalManagementSystem.dto.mapping.PatientToPatientResponseDto;
import com.example.HospitalManagementSystem.entity.Patient;
import com.example.HospitalManagementSystem.exception.RecordNotFoundException;
import com.example.HospitalManagementSystem.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PatientService {

    private PatientRepository patientRepository;
    private PatientRequestDtoToPatient requestMapper;
    private PatientToPatientResponseDto responseMapper;

    public PatientService(PatientRepository patientRepository,
                          PatientRequestDtoToPatient requestMapper,
                          PatientToPatientResponseDto responseMapper) {
        this.patientRepository = patientRepository;
        this.requestMapper = requestMapper;
        this.responseMapper = responseMapper;
    }

    // Save a new patient as an active record.
    public PatientResponseDto createPatient(PatientRequestDto request){
        Patient patient = requestMapper.mapToPatient(request);
        patient.setIsDeleted(false);
        return responseMapper.mapToResponseDto(patientRepository.save(patient));
    }

    // Return an active patient with this ID.
    public PatientResponseDto getPatient(Long id){
        Patient patient = patientRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RecordNotFoundException("Patient not found"));
        return responseMapper.mapToResponseDto(patient);
    }

    // Return the patients that have not been deleted.
    public List<PatientResponseDto> getAllPatient(){
        List<Patient> patients = patientRepository.findByIsDeletedFalse();
        if (patients.isEmpty()) throw new RecordNotFoundException("Patients not found");

        return patients.stream().map(responseMapper::mapToResponseDto).toList();
    }

    // Copy new details into the existing patient record.
    public PatientResponseDto updatePatient(Long id, PatientRequestDto request){
        Patient patient = patientRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RecordNotFoundException("Patient does not exist. Please create a new record"));

        requestMapper.copyToPatient(request, patient);
        return responseMapper.mapToResponseDto(patientRepository.save(patient));
    }

    // Mark this patient as deleted but keep the row.
    public Boolean softDeletePatient(Long id){

        Patient patient = patientRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RecordNotFoundException("Patient to be deleted was not found"));
        patient.setIsDeleted(true);
        patientRepository.save(patient);

        return true;
    }

    // Remove this patient row from the database.
    public Boolean hardDeletePatient(Long id){

        Patient patient = patientRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RecordNotFoundException("Patient to be deleted was not found"));
        patientRepository.delete(patient);
        return true;
    }

}

