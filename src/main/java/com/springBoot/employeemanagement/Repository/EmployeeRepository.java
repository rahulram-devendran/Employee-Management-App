package com.springBoot.employeemanagement.Repository;

import com.springBoot.employeemanagement.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
