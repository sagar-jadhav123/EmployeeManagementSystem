package com.example.project1.service;

import com.example.project1.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);

    EmployeeDto getEmployeeById(Long employeeId);

    List<EmployeeDto> getAllEmployee();

    EmployeeDto updateEmployeeDetail(Long employeeId, EmployeeDto updateEmployee);

    void deleteEmployee(Long employeeId);
}
