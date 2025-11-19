package com.sgr.learn.Service;

import com.sgr.learn.Entity.Employee;
import com.sgr.learn.Entity.Student;
import com.sgr.learn.Repositories.EmployeeRepository;
import com.sgr.learn.Requestmodel.AddEmployeeRequest;
import com.sgr.learn.Requestmodel.UpdateEmployeeRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.mapper.EmployeeMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements  EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public  ApiResponse<Employee> addEmployee(AddEmployeeRequest request) {
        if (employeeRepository.existsByEmail(request.getEmail())) {
            return  ApiResponse.failure( "Email already exists");
            //throw new IllegalArgumentException("Email already exists");
        }
        if (employeeRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            return  ApiResponse.failure( "Phone number already exists");
            //throw new IllegalArgumentException("Phone number already exists");
        }

        ///
        ///Employee emp=new Employee();
        ///emp.setFirstName(request.getFirstName());
        ///emp.setMiddleName(request.getMiddleName());
        ///emp.setLastName(request.getLastName());
        ///emp.setEmail(request.getEmail());
        ///
        /// employeeRepository.save(emp);
        ///

        Employee employee = EmployeeMapper.toEntity(request);
        employeeRepository.save(employee);
        return  ApiResponse.success( employee,"Added successfully");
    }

    public ApiResponse<Employee> updateEmployee(Long id, UpdateEmployeeRequest request) {
        Optional<Employee> existing = employeeRepository.findById(id);
        if (existing.isEmpty()) {
            return  ApiResponse.failure( "Employee not found");
          //  throw new IllegalArgumentException("Employee not found");
        }
        Employee employee = existing.get();
        EmployeeMapper.updateEntity(employee, request);
        employeeRepository.save(employee);
        return  ApiResponse.success( employee,"Updated successfully");
    }

    @Override
    public ApiResponse<Employee> getEmployeeById(Long id) {

        Optional<Employee> optional = employeeRepository.findById(id);
        if (optional.isEmpty()) {
           // throw new RuntimeException("Employee not found with ID: " + id);
            return  ApiResponse.failure("Employee not found with ID: " + id);
        }
        Employee employee = optional.get();
        return  ApiResponse.success(employee, "success");

    }

    @Override
    public ApiResponse<Employee> deleteEmployeeById(Long id) {
        Optional<Employee> optional = employeeRepository.findById(id);
        if (optional.isEmpty()) {
            return  ApiResponse.failure("Employee not found with ID: " + id);
            //throw new RuntimeException("Employee not found with ID: " + id);
        }
        Employee employee = optional.get();
        //return  ApiResponse.success(employee, "success");
        //Employee employee = optional.get();
        employeeRepository.delete(employee);
        return  ApiResponse.success(null, "deleted success");
    }

    @Override
    public ApiResponse<List<Employee>> getAllEmployess() {
        List<Employee> employees = employeeRepository.findAll();
      //  List<Employee> = /employeeRepository.findAll();
        return  ApiResponse.success(employees, "success");
    }
}
