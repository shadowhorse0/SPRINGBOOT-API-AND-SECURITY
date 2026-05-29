package com.weapp.API.service;

import com.weapp.API.dto.ApiResponse;
import com.weapp.API.dto.UserRequest;
import com.weapp.API.dto.UserResponse;
import com.weapp.API.model.User;
import com.weapp.API.repository.UserRepository;
import java.util.List;
import org.apache.catalina.connector.Request;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public ApiResponse<UserResponse> createUser(UserRequest request) {
    User userEntity = new User(
      request.getName(),
      request.getEmail(),
      request.getPhone()
    );

    User savedUser = userRepository.save(userEntity);
    UserResponse userResponse = new UserResponse(
      savedUser.getId().toString(),
      savedUser.getName(),
      savedUser.getEmail()
    );

    ApiResponse<UserResponse> apiResponse = new ApiResponse<UserResponse>(
      true,
      "User Created Successfully",
      userResponse
    );
    return apiResponse;
  }

  public ApiResponse<List<User>> getUsers() {
    List<User> users = userRepository.findAll();

    ApiResponse<List<User>> apiResponse = new ApiResponse<List<User>>(
      true,
      "Users Retrieved Successfully",
      users
    );

    return apiResponse;
  }

  public ApiResponse<User> getUserById(Long id) {
    User user = userRepository
      .findById(id)
      .orElseThrow(() ->
        new ResponseStatusException(
          HttpStatus.NOT_FOUND,
          "User not found with id: " + id
        )
      );

    ApiResponse<User> apiResponse = new ApiResponse<User>(
      true,
      "Users Retrieved Successfully",
      user
    );

    return apiResponse;
  }

  public ApiResponse<User> updateUser(Long id,UserRequest request) {
    User user = userRepository
      .findById(id)
      .orElseThrow(() ->
        new ResponseStatusException(
          HttpStatus.NOT_FOUND,
          "User you are trying to update not present."
        )
      );

    user.setName(request.getName());
    user.setEmail(request.getEmail());
    user.setPhone(request.getPhone());
    
    User savedUser = userRepository.save(user);

    return new ApiResponse<User>(true, "User updated successfully", savedUser);
  }
}
