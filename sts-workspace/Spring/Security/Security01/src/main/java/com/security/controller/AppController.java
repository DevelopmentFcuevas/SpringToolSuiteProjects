package com.security.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AppController {
	//fuente: http://cristianruizblog.com/spring-boot-security-login/
	//fuente: https://www.youtube.com/watch?v=3JZZ6tkajdY&list=PLcaI8vM1NK3shYLtepxWTPse0RZ88ojl5&index=4
		
	@GetMapping({"/","/login"})
	public String index() {
		return "index";
	}
	
	@GetMapping("/menu")
	public String menu() {
		return "menu";
	}
	
	@GetMapping("/user")
	public String user() {
		return "user";
	}
	
	@GetMapping("/admin")
	public String admin() {
		return "admin";
	}
}
