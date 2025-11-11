package com.intern.EmployeeSalary.controller;

import com.intern.EmployeeSalary.exception.NotFoundException;
import com.intern.EmployeeSalary.model.Employee;
import com.intern.EmployeeSalary.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping("/")
    public ResponseEntity<Employee> create(@Valid @RequestBody Employee employee) {
        Employee saved = service.create(employee);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return service.findById(id)
                .orElseThrow(() -> new NotFoundException("Employee not found: " + id));
    }

    @GetMapping("/all")
    public List<Employee> getAll() {
        return service.findAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = service.deleteById(id);
        if (!removed) throw new NotFoundException("Employee not found: " + id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/update-salary")
    public Employee updateSalary(@RequestParam Long id, @RequestParam Double salary) {
        return service.updateSalary(id, salary);
    }

    @GetMapping("/average-salary")
    public Map<String, Double> averageSalaryPerDepartment() {
        return service.averageSalaryPerDepartment();
    }

    @GetMapping("/highest-salary")
    public Employee highestPaid() {
        return service.highestPaidEmployee()
                .orElseThrow(() -> new NotFoundException("No employees present"));
    }

    @GetMapping("/above-average")
    public List<Employee> aboveAverage(@RequestParam(required = false) String department) {
        if (department == null || department.isBlank()) {
            return service.employeesAboveAverage();
        } else {
            return service.employeesAboveDepartmentAverage(department);
        }
    }
}
