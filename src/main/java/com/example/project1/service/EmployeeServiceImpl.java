package com.example.project1.service;

import com.example.project1.dto.EmployeeDto;
import com.example.project1.entity.Employee;
import com.example.project1.exception.ResourceNotFoundException;
import com.example.project1.mapper.EmployeeMapper;
import com.example.project1.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {

        Employee employee = EmployeeMapper.toEntity(employeeDto);
        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.toDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
                   Employee employee = employeeRepository.findById(employeeId)
                           .orElseThrow(() ->
                                   new ResourceNotFoundException("Employee is not exist for given id :" + employeeId));
           return EmployeeMapper.toDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployee() {

        List<Employee> employees = employeeRepository.findAll();

        return employees.stream().map((employee) -> EmployeeMapper.toDto(employee)).
                collect(Collectors.toList());

    }

    @Override
    public EmployeeDto updateEmployeeDetail(Long employeeId, EmployeeDto updateEmployee) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(() ->
                new ResourceNotFoundException("Employee not found for the given id :" + employeeId));

        employee.setFirstName(updateEmployee.getFirstName());
        employee.setLastName(updateEmployee.getLastName());
        employee.setEmail(updateEmployee.getEmail());



        return EmployeeMapper.toDto(employeeRepository.save(employee));
    }

    @Override
    public void deleteEmployee(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(() ->
                new ResourceNotFoundException("Employee not found for given id : " + employeeId));

        employeeRepository.deleteById(employeeId);


    }


}
