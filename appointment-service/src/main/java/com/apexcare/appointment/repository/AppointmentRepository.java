package com.apexcare.appointment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apexcare.appointment.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}