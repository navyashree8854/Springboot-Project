package com.tcs.Employee_ms.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;


@Entity
public class Employee {

    @Id
    @NotBlank(message = "name cannot be null,empty,space ")
    private String name;
    
    @Email(message = " enter valid email ")
    @NotBlank(message = "email cannot be null,empty,space ")
    private String email;
    
    
@Positive(message = "salary should >=0")
    private double salary;

@NotBlank(message = "dept cannot be null,empty,space ")
    private String dept;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }
}