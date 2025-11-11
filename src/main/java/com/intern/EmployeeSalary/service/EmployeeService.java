package com.intern.EmployeeSalary.service;

import com.intern.EmployeeSalary.model.Employee;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface EmployeeService {
    Employee create(Employee e);
    Optional<Employee> findById(Long id);
    List<Employee> findAll();
    boolean deleteById(Long id);
    Employee updateSalary(Long id, Double newSalary);
    Map<String, Double> averageSalaryPerDepartment();
    Optional<Employee> highestPaidEmployee();
    List<Employee> employeesAboveAverage();
    List<Employee> employeesAboveDepartmentAverage(String department);
}
