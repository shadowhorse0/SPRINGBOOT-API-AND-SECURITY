package com.weapp.API.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.weapp.API.JWT.JwtUtil;
import com.weapp.API.dto.ApiResponse;
import com.weapp.API.dto.UserRequest;
import com.weapp.API.dto.UserResponse;
import com.weapp.API.model.User;
import com.weapp.API.service.UserService;

import io.jsonwebtoken.Claims;

import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/api/v1/users")
public class UserController {
  private final UserService userService;
    private final JwtUtil JWT;


  public UserController(UserService userService, JwtUtil JWT){
    this.userService = userService;
    this.JWT = JWT;
  }

  @PostMapping
  public ResponseEntity<ApiResponse<UserResponse>> createUser(@RequestBody UserRequest request) {
      //TODO: process POST request
      ApiResponse<UserResponse> response = userService.createUser(request);
      return new ResponseEntity<>(response,HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<ApiResponse> getUsers() {

      ApiResponse<List<User>> response = userService.getUsers();
      return new ResponseEntity<>(response,HttpStatus.OK);
  }
  
  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse> getUserById(@PathVariable Long id) {
    ApiResponse<User> response = userService.getUserById(id);
    return new ResponseEntity<>(response,HttpStatus.OK);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse> UpdateUserById(@RequestBody UserRequest request,@PathVariable Long id) {
      //TODO: process POST request
      ApiResponse<User> response = userService.updateUser(id, request);
      
    return new ResponseEntity<>(response,HttpStatus.OK);
  }

  @GetMapping("/auth/token")
  public String getToken() {
      return JWT.generateToken("Vaibhav");
  }

  @GetMapping("/auth/token/{token}")
  public Claims getMethodName(@PathVariable String token) {
      return JWT.extractAllClaims(token);
  }
  
  
  
  
  
  
  

}
