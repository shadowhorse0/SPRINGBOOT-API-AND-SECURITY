package com.weapp.API.exception;

import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

  private static final Logger logger = LoggerFactory.getLogger(
    GlobalExceptionHandler.class
  );

  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ErrorDetails> handleResourceNotFound(
    ResourceNotFoundException ex,
    WebRequest request
  ) {
    String traceId = UUID.randomUUID().toString();
    logger.error("[Trace Id : {}] Internal Server Error: ", traceId, ex);
    ErrorDetails errorResponse = new ErrorDetails(
      HttpStatus.NOT_FOUND.getReasonPhrase(),
      traceId
    );

    return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(ResponseStatusException.class)
  public ResponseEntity<ErrorDetails> handleResponseStatusException(
    ResponseStatusException ex,
    WebRequest request
  ){
    String traceId = UUID.randomUUID().toString();
    String cleanMessage = ex.getReason();

    ErrorDetails errorResponse = new ErrorDetails(cleanMessage, traceId);

    return new ResponseEntity<>(errorResponse,ex.getStatusCode());
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorDetails> handleAllUncaughException(
    Exception ex,
    WebRequest request
  ) {
    String traceId = UUID.randomUUID().toString();
    logger.error("[Trace Id : {}] Internal Server Error: ", traceId, ex);

    ErrorDetails errorResponse = new ErrorDetails(
      ex.getMessage(),
      traceId
    );

    return new ResponseEntity<>(
      errorResponse,
      HttpStatus.INTERNAL_SERVER_ERROR
    );
  }
}
