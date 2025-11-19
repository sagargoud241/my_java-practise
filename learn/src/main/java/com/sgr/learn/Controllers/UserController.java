package com.sgr.learn.Controllers;

import com.sgr.learn.Entity.Employee;
import com.sgr.learn.Entity.User;
import com.sgr.learn.Requestmodel.AddEmployeeRequest;
import com.sgr.learn.Requestmodel.AddUserRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.Service.EmployeeService;
import com.sgr.learn.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public ResponseEntity<ApiResponse<User>> addEmployee(@Valid @RequestBody AddUserRequest request) {
        return ResponseEntity.ok(service.addUser(request));
    }
}
