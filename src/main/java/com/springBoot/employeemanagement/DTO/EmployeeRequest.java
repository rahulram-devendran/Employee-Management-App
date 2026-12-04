package com.springBoot.employeemanagement.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeRequest(
        String firstName,
        String lastName,
        String email,
        String department,
        String designation,
        BigDecimal salary,
        LocalDate joiningDate,
        Boolean active
){}
