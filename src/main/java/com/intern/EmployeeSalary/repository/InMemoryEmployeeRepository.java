package com.intern.EmployeeSalary.repository;

import com.intern.EmployeeSalary.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryEmployeeRepository {
    private final CopyOnWriteArrayList<Employee> employees = new CopyOnWriteArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public Employee save(Employee e) {
        if (e.getId() == null) {
            e.setId(idGenerator.incrementAndGet());
        } else {
            employees.removeIf(emp -> emp.getId().equals(e.getId()));
        }
        employees.add(e);
        return e;
    }

    public Optional<Employee> findById(Long id) {
        return employees.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    public List<Employee> findAll() {
        return new ArrayList<>(employees);
    }

    public boolean deleteById(Long id) {
        return employees.removeIf(e -> e.getId().equals(id));
    }

    public List<Employee> findByDepartment(String department) {
        return employees.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    public void clear() {
        employees.clear();
    }
}
