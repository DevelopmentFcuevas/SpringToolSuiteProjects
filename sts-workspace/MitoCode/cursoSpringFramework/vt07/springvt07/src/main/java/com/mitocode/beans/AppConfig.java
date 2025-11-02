package com.mitocode.beans;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	
	@Bean
	public Mundo mundo() {
		//simplemente retorna una nueva instancia de esta clase.
		return new Mundo();
	}

}
