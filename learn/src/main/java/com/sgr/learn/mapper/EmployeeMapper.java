package com.sgr.learn.mapper;

import com.sgr.learn.Entity.Employee;
import com.sgr.learn.Requestmodel.AddEmployeeRequest;
import com.sgr.learn.Requestmodel.UpdateEmployeeRequest;

import java.time.LocalDateTime;

public class EmployeeMapper {
    public static Employee toEntity(AddEmployeeRequest request) {
        return new Employee(
                request.getFirstName(),
                request.getMiddleName(),
                request.getLastName(),
                request.getEmail(),
                request.getPhoneNumber(),
                request.getDepartment(),
                request.getPosition(),
                request.getSalary(),
                request.getCreatedBy()
        );
    }

    public static void updateEntity(Employee employee, UpdateEmployeeRequest request) {
        if (request.getFirstName() != null) employee.setFirstName(request.getFirstName());
        if (request.getMiddleName() != null) employee.setMiddleName(request.getMiddleName());
        if (request.getLastName() != null) employee.setLastName(request.getLastName());
        if (request.getEmail() != null) employee.setEmail(request.getEmail());
        if (request.getPhoneNumber() != null) employee.setPhoneNumber(request.getPhoneNumber());
        if (request.getDepartment() != null) employee.setDepartment(request.getDepartment());
        if (request.getPosition() != null) employee.setPosition(request.getPosition());
        if (request.getSalary() != null) employee.setSalary(request.getSalary());
        employee.setUpdatedBy(request.getUpdatedBy());
        employee.setUpdatedDate(LocalDateTime.now());
    }
}
