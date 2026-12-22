-- Employee Management System Database

-- Create the database
CREATE DATABASE IF NOT EXISTS employee_management;

USE employee_management;

-- Create the departments table
CREATE TABLE IF NOT EXISTS departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL,

    CHECK (department_id > 0),
    CHECK (TRIM(department_name) <> '')
);

-- Create the employees table
CREATE TABLE IF NOT EXISTS employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100) NOT NULL,
    base_salary DECIMAL(12,2) NOT NULL,
    employee_type ENUM('Manager', 'Developer') NOT NULL,
    bonus DECIMAL(12,2) DEFAULT 0,
    overtime_hours INT DEFAULT 0,
    overtime_rate DECIMAL(12,2) DEFAULT 0,
    department_id INT,

    CHECK (employee_id > 0),
    CHECK (TRIM(employee_name) <> ''),
    CHECK (base_salary >= 0),
    CHECK (bonus >= 0),
    CHECK (overtime_hours >= 0),
    CHECK (overtime_rate >= 0),

    FOREIGN KEY (department_id)
        REFERENCES departments(department_id)
);