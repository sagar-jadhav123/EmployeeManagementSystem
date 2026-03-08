package com.example.project1.controller;

import com.example.project1.dto.EmployeeDto;
import com.example.project1.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/employees")
public class EmployeeController {
        private EmployeeService employeeService;

        @PostMapping
        public  ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto){
            EmployeeDto savedEmployee = employeeService.createEmployee(employeeDto);
            return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
        }

        @GetMapping("{id}")
        public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long employeeId){
            EmployeeDto employeeDto = employeeService.getEmployeeById( employeeId);
            return ResponseEntity.ok(employeeDto);
        }

        @GetMapping
        public ResponseEntity<List<EmployeeDto>> getAllEmployee(){
           List<EmployeeDto> employeeDtoList = employeeService.getAllEmployee();
           return ResponseEntity.ok(employeeDtoList);
        }

        @PutMapping("{id}")
        public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("id") Long employeeId, @RequestBody EmployeeDto updateEmployee){
            EmployeeDto employeeDto = employeeService.updateEmployeeDetail(employeeId,updateEmployee);

            return ResponseEntity.ok(employeeDto);

        }

        @DeleteMapping("{Id}")
        public ResponseEntity<String> deleteEmployee(@PathVariable("Id") Long employeeId){
            employeeService.deleteEmployee(employeeId);
            return ResponseEntity.ok("Employee detail deleted !");
        }


}
