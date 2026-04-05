package com.finance.in.exception;

import java.util.*;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler 
{
	//validation error
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public Map<String,String>handleValidationErrors(MethodArgumentNotValidException ex)
	{
		Map<String,String> errors =new HashMap<>();
		ex.getBindingResult().getFieldErrors().forEach(error->{
			errors.put(error.getField(),error.getDefaultMessage());
		});
		return errors;
	}
	
	//custom not found
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public Map<String,String>handleNotFound(ResourceNotFoundException ex)
	{
		 Map<String ,String> error=new HashMap<>();
		 error.put("error",ex.getMessage());
		 return error;
	}
}
