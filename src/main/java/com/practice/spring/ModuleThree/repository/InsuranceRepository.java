package com.practice.spring.ModuleThree.repository;

import com.practice.spring.ModuleThree.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}