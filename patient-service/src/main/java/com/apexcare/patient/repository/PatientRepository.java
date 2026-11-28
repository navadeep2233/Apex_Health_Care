package com.apexcare.patient.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apexcare.patient.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {

}