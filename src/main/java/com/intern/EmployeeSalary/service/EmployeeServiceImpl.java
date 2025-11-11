package com.intern.EmployeeSalary.service;

import com.intern.EmployeeSalary.model.Employee;
import com.intern.EmployeeSalary.repository.InMemoryEmployeeRepository;
import com.intern.EmployeeSalary.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final InMemoryEmployeeRepository repo;

    public EmployeeServiceImpl(InMemoryEmployeeRepository repo) {
        this.repo = repo;
    }

    @Override
    public Employee create(Employee e) {
        e.setId(null);
        return repo.save(e);
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public List<Employee> findAll() {
        return repo.findAll();
    }

    @Override
    public boolean deleteById(Long id) {
        return repo.deleteById(id);
    }

    @Override
    public Employee updateSalary(Long id, Double newSalary) {
        Employee emp = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Employee not found: " + id));
        emp.setSalary(newSalary);
        repo.save(emp);
        return emp;
    }

    @Override
    public Map<String, Double> averageSalaryPerDepartment() {
        List<Employee> all = repo.findAll();
        return all.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ));
    }

    @Override
    public Optional<Employee> highestPaidEmployee() {
        return repo.findAll().stream()
                .max(Comparator.comparingDouble(Employee::getSalary));
    }

    @Override
    public List<Employee> employeesAboveAverage() {
        List<Employee> all = repo.findAll();
        if (all.isEmpty()) return Collections.emptyList();
        double avg = all.stream().mapToDouble(Employee::getSalary).average().orElse(0);
        return all.stream().filter(e -> e.getSalary() > avg).collect(Collectors.toList());
    }

    @Override
    public List<Employee> employeesAboveDepartmentAverage(String department) {
        List<Employee> dept = repo.findByDepartment(department);
        if (dept.isEmpty()) return Collections.emptyList();
        double avg = dept.stream().mapToDouble(Employee::getSalary).average().orElse(0);
        return dept.stream().filter(e -> e.getSalary() > avg).collect(Collectors.toList());
    }
}
