package com.example.mini_hr_backend.controller;


import com.example.mini_hr_backend.entity.Employee;
import com.example.mini_hr_backend.service.EmployeeService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:3000") // For FE call api
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> getAll() {
        return employeeService.getAll();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return employeeService.getById(id);
    }

    @PostMapping
    public Employee create(@RequestBody CreateEmployeeRequest request) {
        Employee employee = new Employee();
        employee.setFirstName(request.firstName);
        employee.setLastName(request.lastName);
        employee.setEmail(request.email);
        employee.setPhone(request.phone);
        employee.setPosition(request.position);
        employee.setDepartmentId(request.departmentId);
        employee.setActive(true);

        return employeeService.create(employee, request.initialSalary);
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee employee) {
        return employeeService.update(id, employee);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        employeeService.delete(id);
    }

    @PostMapping("/{id}/salary")
    public void updateSalary(@PathVariable Long id, @RequestBody UpdateSalaryRequest request) {
        employeeService.updateSalary(id, request.newSalary, request.note);
    }


    static class CreateEmployeeRequest {
        public String firstName;
        public String lastName;
        public String email;
        public String phone;
        public String position;
        public Integer departmentId;
        public Double initialSalary;
    }

    @Data
    static class UpdateSalaryRequest {
        public Double newSalary;
        public String note;
    }
}
