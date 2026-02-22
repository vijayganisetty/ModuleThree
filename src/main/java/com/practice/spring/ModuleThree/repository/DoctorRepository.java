package com.practice.spring.ModuleThree.repository;

import com.practice.spring.ModuleThree.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}