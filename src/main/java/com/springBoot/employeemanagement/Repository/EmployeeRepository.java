package com.springBoot.employeemanagement.Repository;

import com.springBoot.employeemanagement.Entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    Page<Employee> findByDepartmentIgnoreCase(String department,Pageable pageable);
}
