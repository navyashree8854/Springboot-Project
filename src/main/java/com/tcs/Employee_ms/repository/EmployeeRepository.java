package com.tcs.Employee_ms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.Employee_ms.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, String> {

}