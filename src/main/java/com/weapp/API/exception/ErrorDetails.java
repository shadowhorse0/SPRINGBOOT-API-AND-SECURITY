package com.weapp.API.exception;

import java.time.LocalDateTime;

public class ErrorDetails {
  private LocalDateTime timestamp;
  private String message;
  private String traceId;

  public ErrorDetails(String message, String traceId) {
    this.timestamp = LocalDateTime.now();
    this.message = message;
    this.traceId = traceId;
  }

  public String getTraceId() {
    return traceId;
  }

  public void setTraceId(String traceId) {
    this.traceId = traceId;
  }

  public LocalDateTime getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(LocalDateTime timestamp) {
    this.timestamp = timestamp;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }


  
  
}
