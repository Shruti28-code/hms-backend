package com.hospital.controller;

import com.hospital.model.Patient;
import com.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*")   // allows frontend to call this API
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;

    // ── GET all patients ──
    @GetMapping
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // ── GET single patient by ID ──
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        Optional<Patient> patient = patientRepository.findById(id);
        return patient
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ── POST - add new patient ──
    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return patientRepository.save(patient);
    }

    // ── PUT - update patient ──
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id,
                                                  @RequestBody Patient updated) {
        return patientRepository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setAge(updated.getAge());
            existing.setGender(updated.getGender());
            existing.setBloodGroup(updated.getBloodGroup());
            existing.setPhone(updated.getPhone());
            existing.setDisease(updated.getDisease());
            existing.setStatus(updated.getStatus());
            existing.setAdmitDate(updated.getAdmitDate());
            existing.setNotes(updated.getNotes());
            return ResponseEntity.ok(patientRepository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ── DELETE patient ──
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        if (!patientRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        patientRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ── GET patients by status ──
    @GetMapping("/status/{status}")
    public List<Patient> getByStatus(@PathVariable String status) {
        return patientRepository.findByStatus(status);
    }

    // ── GET patients by name search ──
    @GetMapping("/search")
    public List<Patient> searchByName(@RequestParam String name) {
        return patientRepository.findByNameContainingIgnoreCase(name);
    }
}
