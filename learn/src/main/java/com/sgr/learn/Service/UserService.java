package com.sgr.learn.Service;
import com.sgr.learn.Entity.User;
import com.sgr.learn.Requestmodel.AddUserRequest;
import com.sgr.learn.Requestmodel.UpdateUserRequest;
import com.sgr.learn.Responsemodel.ApiResponse;

import java.util.List;

public interface UserService {
    ApiResponse<User> addUser(AddUserRequest request);


   /// ApiResponse<User> updateUser(long id,UpdateUserRequest request)
    ///ApiResponse<User> updateUser(Long id, UpdateUserRequest request);
    ///User createUser(User user);

   /// ApiResponse<User> getUserById(Long id);
    ///ApiResponse<User> deleteUserById(Long id);
    ///ApiResponse<List<User>> getAllUser();
}
