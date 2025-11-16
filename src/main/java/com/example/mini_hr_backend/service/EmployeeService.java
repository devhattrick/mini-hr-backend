package com.example.mini_hr_backend.service;

import com.example.mini_hr_backend.entity.Employee;
import com.example.mini_hr_backend.entity.SalaryHistory;
import com.example.mini_hr_backend.repository.EmployeeRepository;
import com.example.mini_hr_backend.repository.SalaryHistoryRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final SalaryHistoryRepository salaryHistoryRepository;

    public EmployeeService(EmployeeRepository employeeRepository,
                           SalaryHistoryRepository salaryHistoryRepository) {
        this.employeeRepository = employeeRepository;
        this.salaryHistoryRepository = salaryHistoryRepository;
    }

    public List<Employee> getAll() {
        List<Employee> employees = employeeRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
        employees.forEach(this::attachLatestSalary);
        return employees;
    }

    public Employee getById(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow();
        attachLatestSalary(employee);
        return employee;
    }

    public Employee create(Employee employee, Double initialSalary) {
        Employee saved = employeeRepository.save(employee);

        if (initialSalary != null) {
            SalaryHistory sh = new SalaryHistory();
            sh.setEmployeeId(saved.getId());
            sh.setAmount(initialSalary);
            sh.setEffectiveDate(LocalDate.now());
            sh.setNote("Initial salary");

            salaryHistoryRepository.save(sh);
        }

        return saved;
    }

    public Employee update(Long id, Employee updated) {
        Employee existing = getById(id);
        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setPosition(updated.getPosition());
        existing.setDepartmentId(updated.getDepartmentId());
        existing.setActive(updated.getActive());
        return employeeRepository.save(existing);
    }

    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }

    public void updateSalary(Long employeeId, Double newSalary, String note) {
        SalaryHistory sh = new SalaryHistory();
        sh.setEmployeeId(employeeId);
        sh.setAmount(newSalary);
        sh.setEffectiveDate(LocalDate.now());
        sh.setNote(note);

        salaryHistoryRepository.save(sh);
    }

    private void attachLatestSalary(Employee employee) {
        if (employee == null || employee.getId() == null) {
            return;
        }
        salaryHistoryRepository.findTopByEmployeeIdOrderByEffectiveDateDescIdDesc(employee.getId())
                .ifPresent(sh -> employee.setSalary(sh.getAmount()));
    }
}
