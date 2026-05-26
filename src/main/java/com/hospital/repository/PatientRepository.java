package com.hospital.repository;

import com.hospital.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Find by status (Active, Critical, etc.)
    List<Patient> findByStatus(String status);

    // Search by name containing a keyword (case-insensitive)
    List<Patient> findByNameContainingIgnoreCase(String name);
}
