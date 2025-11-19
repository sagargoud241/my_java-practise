package com.sgr.learn.Controllers;
import com.sgr.learn.Entity.Employee;
import com.sgr.learn.Requestmodel.AddEmployeeRequest;
import com.sgr.learn.Requestmodel.UpdateEmployeeRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.Service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private  EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> addEmployee(@Valid @RequestBody AddEmployeeRequest request) {
       // Employee employee = employeeService.addEmployee(request);
        //return ResponseEntity.ok(ApiResponse.success(employee, "Employee created successfully"));
        return ResponseEntity.ok(employeeService.addEmployee(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> updateEmployee(@PathVariable Long id, @Valid @RequestBody UpdateEmployeeRequest request) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, request));

       // Employee updatedEmployee = employeeService.updateEmployee(id, request);
        //return ResponseEntity.ok(ApiResponse.success(updatedEmployee, "Employee updated successfully"));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> getEmployeeById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Employee>> deleteEmployeeById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.deleteEmployeeById(id));
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<Employee>>> getAllEmployess() {
        return ResponseEntity.ok(employeeService.getAllEmployess());
    }
}