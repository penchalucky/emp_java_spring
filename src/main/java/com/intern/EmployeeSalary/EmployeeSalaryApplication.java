package com.intern.EmployeeSalary;

import com.intern.EmployeeSalary.model.Employee;
import com.intern.EmployeeSalary.repository.InMemoryEmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EmployeeSalaryApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmployeeSalaryApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(InMemoryEmployeeRepository repo) {
        return args -> {
            repo.save(new Employee(null, "Alice", 75000.0, "Engineering"));
            repo.save(new Employee(null, "Bob", 68000.0, "Engineering"));
            repo.save(new Employee(null, "Charlie", 82000.0, "Sales"));
            repo.save(new Employee(null, "Diana", 64000.0, "Sales"));
            repo.save(new Employee(null, "Eve", 90000.0, "Management"));
        };
    }
}
