package com.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {
	/*
	usuario: user
	password: 4a5c1472-480a-48a1-9859-cfc567582621
	*/
	
	//Punto de acceso
	@GetMapping
	public String index() {
		return "<b>Entramos</b>";
	}
	
}
