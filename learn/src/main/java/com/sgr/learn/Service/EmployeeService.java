package com.sgr.learn.Service;

import com.sgr.learn.Entity.Employee;
import com.sgr.learn.Requestmodel.AddEmployeeRequest;
import com.sgr.learn.Requestmodel.UpdateEmployeeRequest;
import com.sgr.learn.Responsemodel.ApiResponse;

import java.util.List;

public interface EmployeeService {
    ApiResponse<Employee> addEmployee(AddEmployeeRequest request);

    ApiResponse<Employee> updateEmployee(Long id, UpdateEmployeeRequest request);

    ApiResponse<Employee> getEmployeeById(Long id);

    ApiResponse<Employee> deleteEmployeeById(Long id);

    ApiResponse<List<Employee>> getAllEmployess();
}
