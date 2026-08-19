package com.tcs.Employee_ms.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.Employee_ms.entity.Employee;
import com.tcs.Employee_ms.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public String createEmp(@Valid @RequestBody Employee employee) {
        return employeeService.createEmp(employee);
    }

    @GetMapping("/{email}")
    public Optional<Employee> fetchEmployeeId(@PathVariable String email) {
        return employeeService.fetchById(email);
    }

    @GetMapping
    public List<Employee> fetchAllemployee() {
        return employeeService.fetchAll();
    }

    @PutMapping("/{email}")
    public String updateEmployeeById(@Valid @PathVariable String email,@RequestBody Employee employee) {
        return employeeService.updateEmp(email, employee);
    }

    @DeleteMapping("/{email}")
    public String deleteById(@PathVariable String email) {
        return employeeService.deleteById(email);
    }

    @DeleteMapping
    public String deleteAll() {
        return employeeService.deleteAll();
    }
}