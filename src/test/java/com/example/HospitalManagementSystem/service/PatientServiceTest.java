/*
 * Checks basic patient service behavior without a database.
 */

package com.example.HospitalManagementSystem.service;

import com.example.HospitalManagementSystem.dto.PatientRequestDto;
import com.example.HospitalManagementSystem.dto.mapping.PatientRequestDtoToPatient;
import com.example.HospitalManagementSystem.dto.mapping.PatientToPatientResponseDto;
import com.example.HospitalManagementSystem.entity.Patient;
import com.example.HospitalManagementSystem.exception.RecordNotFoundException;
import com.example.HospitalManagementSystem.repository.PatientRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

// Checks basic patient service behavior without a database.
class PatientServiceTest {
    private final PatientRepository repository = mock(PatientRepository.class);
    private final PatientService service = new PatientService(repository,
            new PatientRequestDtoToPatient(), new PatientToPatientResponseDto());

    @Test
    void createsAnActivePatient() {
        PatientRequestDto request = new PatientRequestDto();
        request.setName("Rahul");
        when(repository.save(any(Patient.class))).thenAnswer(call -> {
            Patient patient = call.getArgument(0);
            patient.setId(1L);
            return patient;
        });

        var response = service.createPatient(request);

        assertEquals(1L, response.getId());
        assertEquals("Rahul", response.getName());
        verify(repository).save(argThat(patient -> Boolean.FALSE.equals(patient.getIsDeleted())));
    }

    @Test
    void reportsMissingPatient() {
        when(repository.findByIdAndIsDeletedFalse(99L)).thenReturn(Optional.empty());

        assertThrows(RecordNotFoundException.class, () -> service.getPatient(99L));
    }
}
