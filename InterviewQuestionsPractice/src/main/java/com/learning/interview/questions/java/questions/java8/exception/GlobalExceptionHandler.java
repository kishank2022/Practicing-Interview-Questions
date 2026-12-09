package com.learning.interview.questions.java.questions.java8.exception;

import java.net.http.HttpResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.learning.interview.questions.java.questions.java8.CustomException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(CustomException.class)
	public ResponseEntity<ErrorResponse> handleCustomException(CustomException excep){
		ErrorResponse errResponse = new ErrorResponse(excep.getMessage(), String.valueOf(HttpStatus.BAD_REQUEST));
		return new ResponseEntity<ErrorResponse>(errResponse, HttpStatus.BAD_REQUEST);
	}
}
