package com.mainumby.base.exception;

import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import javax.validation.ConstraintViolationException;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

//Esta clase es nuestro interceptador, dependiendo de la excepcion que reciba va a mostrar un mensaje
@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {
	// resolver excepciones spring boot
	// https://www.youtube.com/watch?v=DVvN-Pbx4ME
	
	@ExceptionHandler
	protected ResponseEntity<ErrorResponse> handleException(NoSuchElementException exc) {
		HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
		return buildResponseEntity(httpStatus, exc);
	}

	@ExceptionHandler
	protected ResponseEntity<ErrorResponse> handleException(DuplicateKeyException exc) {
		HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
		return buildResponseEntity(httpStatus, exc);
	}

	@ExceptionHandler
	protected ResponseEntity<ErrorResponse> handleException(IllegalArgumentException exc) {
		HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
		return buildResponseEntity(httpStatus, exc);
	}
  
	@ExceptionHandler
	protected ResponseEntity<ErrorResponse> handleException(InvalidDataException exc) {
		HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
		List<String> errors = exc.getResult().getFieldErrors().stream().map(FieldError::getDefaultMessage).collect(Collectors.toList());
		return buildResponseEntity(httpStatus, new RuntimeException("Data enviada es invalida"), errors);
	}

	@ExceptionHandler
	protected ResponseEntity<ErrorResponse> handleException(MethodArgumentTypeMismatchException exc) {
		HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
		// Aplica cuando en el URL se envia un argumento invalido, por ejemplo String
		// por Integer
		return buildResponseEntity(httpStatus, new RuntimeException("Tipo de Argumento invalido"));
	}

	@ExceptionHandler
	protected ResponseEntity<ErrorResponse> handleException(Exception exc) {
		//Este metodo es GENERICO
		HttpStatus httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
		return buildResponseEntity(httpStatus, new RuntimeException("Se presento un problema, reporte e intente luego."));
	}

	/**/
	@ExceptionHandler
	protected ResponseEntity<ErrorResponse> handleException(ConstraintViolationException exc) {
		HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
		return buildResponseEntity(httpStatus, exc);
	}
	/**/
	
	
	
	
	
	//Todos los metodos llaman a estos buildResponseEntity, y este metodo dependiendo de los datos que recibe llama a uno o otro dependiendo de la firma.
	//los cuales construyen 
	private ResponseEntity<ErrorResponse> buildResponseEntity(HttpStatus httpStatus, Exception exc) {
		return buildResponseEntity(httpStatus, exc, null);
	}

	private ResponseEntity<ErrorResponse> buildResponseEntity(HttpStatus httpStatus, Exception exc, List<String> errors) {
		ErrorResponse error = new ErrorResponse();
		error.setMessage("USRMSG-" + exc.getMessage());
		error.setStatus(httpStatus.value());
		error.setTimestamp(new Date());
		error.setErrors(errors);
		return new ResponseEntity<>(error, httpStatus);
	}

}
