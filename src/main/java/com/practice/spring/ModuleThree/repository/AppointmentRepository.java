package com.practice.spring.ModuleThree.repository;

import com.practice.spring.ModuleThree.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}