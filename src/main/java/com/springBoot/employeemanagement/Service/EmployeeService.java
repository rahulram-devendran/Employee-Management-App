package com.springBoot.employeemanagement.Service;

import com.springBoot.employeemanagement.Entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee createEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Long id);
    String deleteEmployee(Long id);
    Employee updateEmployee(Long id, Employee employee);
}

