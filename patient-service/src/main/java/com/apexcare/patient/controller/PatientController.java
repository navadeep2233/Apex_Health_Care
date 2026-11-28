package com.apexcare.patient.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.apexcare.patient.entity.Patient;
import com.apexcare.patient.repository.PatientRepository;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientRepository patientRepository;

    public PatientController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // CREATE patient
    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return patientRepository.save(patient);
    }

    // READ all patients
    @GetMapping
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // READ patient by ID
    @GetMapping("/{id}")
    public Patient getPatient(@PathVariable Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    // UPDATE patient
    @PutMapping("/{id}")
    public Patient updatePatient(
            @PathVariable Long id,
            @RequestBody Patient patient) {

        Patient existing = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        existing.setName(patient.getName());
        existing.setAge(patient.getAge());
        existing.setGender(patient.getGender());
        existing.setPhone(patient.getPhone());
        existing.setAddress(patient.getAddress());

        return patientRepository.save(existing);
    }

    // DELETE patient
    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable Long id) {

        patientRepository.deleteById(id);

        return "Patient deleted successfully";
    }
}