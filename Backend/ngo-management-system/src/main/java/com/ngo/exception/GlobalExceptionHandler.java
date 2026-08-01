package com.ngo.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	 @ExceptionHandler(ResourceNotFoundException.class)
	    public ResponseEntity<ErrorResponse> handleResourceNotFound(
	            ResourceNotFoundException ex) {

	        ErrorResponse error = new ErrorResponse(
	                LocalDateTime.now(),
	                HttpStatus.NOT_FOUND.value(),
	                "Not Found",
	                ex.getMessage());

	        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(DuplicateResourceException.class)
	    public ResponseEntity<ErrorResponse> handleDuplicateResource(
	            DuplicateResourceException ex) {

	        ErrorResponse error = new ErrorResponse(
	                LocalDateTime.now(),
	                HttpStatus.CONFLICT.value(),
	                "Conflict",
	                ex.getMessage());

	        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<ErrorResponse> handleException(Exception ex) {

	        ErrorResponse error = new ErrorResponse(
	                LocalDateTime.now(),
	                HttpStatus.INTERNAL_SERVER_ERROR.value(),
	                "Internal Server Error",
	                ex.getMessage());

	        return new ResponseEntity<>(error,
	                HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	
}
