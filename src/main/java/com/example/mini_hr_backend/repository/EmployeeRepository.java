package com.example.mini_hr_backend.repository;

import com.example.mini_hr_backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
