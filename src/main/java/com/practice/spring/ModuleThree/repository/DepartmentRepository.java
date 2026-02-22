package com.practice.spring.ModuleThree.repository;

import com.practice.spring.ModuleThree.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}