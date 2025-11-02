package com.mainumby.base.advice;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
/*
@RestControllerAdvice
public class ApplicationExceptionHandler {
	
	private static final Logger log = LoggerFactory.getLogger(ApplicationExceptionHandler.class);
	
	@ResponseStatus(HttpStatus.BAD_REQUEST)	//el estado que va a acompañar al Mapa de errores.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleInvalidArgument(MethodArgumentNotValidException ex) {
		
		log.info("ApplicationExceptionHandler.class " + ex.getClass());
		
        Map<String, String> errorMap = new HashMap<>();
        
        //Extraer el error y poner en la variable "errorMap"
        ex.getBindingResult()
        	.getFieldErrors()
        	.forEach(error -> {
        		errorMap.put(error.getField(), error.getDefaultMessage());
        	});
        
        //retornar el Mapa de errores
        return errorMap;
    }

}
*/