package com.tcs.Employee_ms.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.tcs.Employee_ms.entity.Employee;
import com.tcs.Employee_ms.repository.EmployeeRepository;



@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public String createEmp(Employee employee) {
        employeeRepository.save(employee);
        return "Data Inserted Successfully";
    }

    public Optional<Employee> fetchById(String id) {
        return employeeRepository.findById(id);
    }

    public List<Employee> fetchAll() {
        return employeeRepository.findAll();
    }

    public String deleteById(String id) {

       employeeRepository.deleteById(id);
        return " data deleted";
    }

    public String deleteAll() {
        employeeRepository.deleteAll();
        return "All Employees Deleted Successfully";
    }

    public String updateEmp(String id, Employee employee) {

      
            Employee existingEmployee = employeeRepository.findById(id).get();

            existingEmployee.setName(employee.getName());
            existingEmployee.setEmail(employee.getEmail());
            existingEmployee.setSalary(employee.getSalary());
            existingEmployee.setDept(employee.getDept());

            employeeRepository.save(existingEmployee);

            return "Employee Updated Successfully";
        }

}