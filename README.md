🧾 Project Description: Employee Salary Processor API
📌 Overview

The Employee Salary Processor API is a Spring Boot RESTful service designed to manage employee data and perform salary-based computations.
It demonstrates clean layered architecture (Controller → Service → Repository), in-memory data handling, and RESTful endpoint design — ideal for learning and applying Java Spring Boot fundamentals and backend logic building.

⚙️ Tech Stack

Language: Java 17

Framework: Spring Boot 3.2.0

Build Tool: Maven

Architecture: REST API layered architecture (Controller, Service, Repository)

Database: None (In-Memory List)

Tools Used: Eclipse IDE, Postman

🧱 Project Structure
com.intern.EmployeeSalary
 ├── controller     → REST endpoints
 ├── service        → Business logic layer
 ├── repository     → In-memory data management
 ├── model          → Employee entity
 ├── exception      → Custom exception handling
 └── EmployeeSalaryApplication.java

🧍‍♂️ Employee Model
Field	Type	Description
id	Long	Unique employee ID
name	String	Employee name
salary	Double	Employee salary
department	String	Department name
🚀 API Endpoints
HTTP Method	Endpoint	Description
POST	/employee/	Create a new employee
GET	/employee/{id}	Get employee by ID
GET	/employee/all	Get all employees
PUT	/employee/update-salary?id=1&salary=80000	Update salary of an employee
DELETE	/employee/{id}	Delete employee by ID
GET	/employee/average-salary	Calculate average salary per department
GET	/employee/highest-salary	Get the highest paid employee
GET	/employee/above-average	Get employees earning above overall average salary

🧮 Core Business Logic (Service Layer)

Calculate average salary per department

Find the highest-paid employee

List employees earning above average salary

Support salary updates and CRUD operations

Use Java Streams for efficient computation
