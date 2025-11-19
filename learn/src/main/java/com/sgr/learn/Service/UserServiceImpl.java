package com.sgr.learn.Service;


import com.sgr.learn.Entity.Employee;
import com.sgr.learn.Entity.User;
import com.sgr.learn.Repositories.UserRepository;
import com.sgr.learn.Requestmodel.AddUserRequest;
import com.sgr.learn.Requestmodel.UpdateUserRequest;
import com.sgr.learn.Responsemodel.ApiResponse;
import com.sgr.learn.mapper.EmployeeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public ApiResponse<User> addUser(AddUserRequest request) {
        if (userRepository.existsByEmailId(request.getEmail())) {
            //throw new IllegalArgumentException("Email already exists");
            return  ApiResponse.failure( "Email already exists");
        }
        User entity = new User();

        entity.setFirstName(request.getFirstName());
        entity.setMiddleName(request.getMiddleName());
        entity.setLastName(request.getLastName());
        ///  full name


       /// return "AddUserRequest{" +
       ///         "firstName='" + firstName + '\'' +
       ///         ", middleName='" + middleName + '\'' +
       ///         ", lastName='" + lastName + '\'' +
       ///         ", email='" + email + '\'' +
       ///         ", nativeName='" + nativeName + '\'' +
       ///         ", address='" + address + '\'' +
       ///         ", city='" + city + '\'' +
       ///         ", state='" + state + '\'' +
       ///         ", phoneNumber='" + phoneNumber + '\'' +
       ///         ", password='" + password + '\'' +
       ///         '}';
        entity.setEmailId(request.getEmail());
        entity.setUserName(request.getEmail());

        entity.setFullNameNative(request.getNativeName());
        entity.setAddress(request.getAddress());
        entity.setCity(request.getCity());
        entity.setState(request.getState());
        entity.setPhoneNumber(request.getPhoneNumber());
        entity.setPassword(request.getPassword());
        entity.setCreatedDate(LocalDateTime.now());
        entity.setCreatedBy("system");
        entity=  userRepository.save(entity);
        return  ApiResponse.success( entity,"Added successfully");
    }


    //  @Override
  //  public ApiResponse<User> getUserById(Long id) {
  //      Optional<User> optional = userRepository.findById(id);
  //      if (optional.isEmpty()) {
  //          // throw new RuntimeException("Employee not found with ID: " + id);
  //          return  ApiResponse.failure("User not found with ID: " + id);
  //      }
  //      User user = optional.get();
  //      return  ApiResponse.success(user, "success");
  //  }
//
  //  @Override
  //  public ApiResponse<User> getUserById(Long id) {
//
  //      Optional<User> optional = userRepository.findById(id);
  //      if (optional.isEmpty()) {
  //          // throw new RuntimeException("Employee not found with ID: " + id);
  //          return  ApiResponse.failure("User not found with ID: " + id);
  //      }
  //      User user = optional.get();
  //      return  ApiResponse.success(user, "success");
//
  //  }
}
