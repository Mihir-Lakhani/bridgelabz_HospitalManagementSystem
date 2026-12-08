/*
 * Looks up and saves patient records with JPA.
 */

package com.example.HospitalManagementSystem.repository;

import com.example.HospitalManagementSystem.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Find a patient only when it is still active.
    public Optional<Patient> findByIdAndIsDeletedFalse(Long id);

    // List only active patients.
    public List<Patient> findByIsDeletedFalse();
}
