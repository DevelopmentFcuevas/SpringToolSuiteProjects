package com.mitocode.beans;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig02 {
	
	//Mundo: tambien podria ser otro objeto que nosotros como programadores definamos.
	
	@Bean
	public Mundo marte() {
		return new Mundo(); //simplemente retornamos una instancia del objeto Mundo.
	}
	
	
	@Bean
	public Mundo saturno() {
		return new Mundo(); //simplemente retornamos una instancia del objeto Mundo.
	}
	
	@Bean
	public Mundo jupiter() {
		return new Mundo(); //simplemente retornamos una instancia del objeto Mundo.
	}

}
