package com.weapp.API.exception;

public class ResourceNotFoundException extends RuntimeException{
  public ResourceNotFoundException(String message){
  super(message);
  }
}
