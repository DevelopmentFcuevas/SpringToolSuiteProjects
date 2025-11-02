package com.mainumby.base.exception;

import org.springframework.validation.BindingResult;

//Esta clase extiende de RuntimeException, es una clase customizada(personalizado)
public class InvalidDataException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	private final transient BindingResult result;
	
	public InvalidDataException(BindingResult result) {
		super();
		this.result = result;
	}

	public InvalidDataException(String message, BindingResult result) {
		super(message);
		this.result = result;
	}

	public BindingResult getResult() {
		return result;
	}
	
}
