package com.example.mini_hr_backend.repository;

import com.example.mini_hr_backend.entity.SalaryHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SalaryHistoryRepository extends JpaRepository<SalaryHistory, Long> {
    List<SalaryHistory> findByEmployeeId(Long employeeId);
    Optional<SalaryHistory> findTopByEmployeeIdOrderByEffectiveDateDescIdDesc(Long employeeId);
}
