package com.springBoot.employeemanagement.Service.Implementation;

import com.springBoot.employeemanagement.DTO.EmployeeRequest;
import com.springBoot.employeemanagement.DTO.EmployeeResponse;
import com.springBoot.employeemanagement.Entity.Employee;
import com.springBoot.employeemanagement.Mapper.EmployeeMapper;
import com.springBoot.employeemanagement.Repository.EmployeeRepository;
import com.springBoot.employeemanagement.Service.EmployeeService;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    public EmployeeServiceImpl(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest employeeRequest) {
        Employee employee = employeeMapper.toEmployee(employeeRequest);
        return employeeMapper.toEmployeeResponse(employee);
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {
        List<Employee> employeeList =
                employeeRepository.findAll();
        return employeeList
                .stream()
                .map(employeeMapper::toEmployeeResponse)
                .toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("This " + id + " is not available"));
        return employeeMapper.toEmployeeResponse(employee);
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Employee ee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee with " + id + " is not available"));

        if(employee.getFirstName()!=null) {
            ee.setFirstName(employee.getFirstName());
        }
        if(employee.getLastName()!=null){
            ee.setLastName(employee.getLastName());
        }
        if(employee.getEmail()!=null){
            ee.setEmail(employee.getEmail());
        }
        if(employee.getDepartment()!=null){
            ee.setDepartment(employee.getDepartment());
        }
        if(employee.getDesignation()!=null){
            ee.setDesignation(employee.getDesignation());
        }
        if(employee.getSalary()!=null && !employee.getSalary().equals(ee.getSalary())){
            ee.setSalary(employee.getSalary());
        }
        if(employee.getJoiningDate()!=null &&
        !employee.getJoiningDate().equals(ee.getJoiningDate())){
            ee.setJoiningDate(employee.getJoiningDate());
        }
        if(employee.getActive()!=null){
            ee.setActive(employee.getActive());
        }

        return employeeRepository.save(ee);
    }

    @Override
    public String deleteEmployee(Long id) {
        Employee e1 = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "This " + id + " is not available"));
        String name = e1.getFirstName()+" "+e1.getLastName();
        employeeRepository.delete(e1);
        return "Employee "+name+" [id:"+id+"] deleted";
    }
}
