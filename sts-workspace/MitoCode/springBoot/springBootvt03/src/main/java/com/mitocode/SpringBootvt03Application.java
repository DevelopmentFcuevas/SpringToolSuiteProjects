package com.mitocode;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootvt03Application implements CommandLineRunner {

	private static Logger LOG = LoggerFactory.getLogger(SpringBootvt03Application.class);
	
	public static void main(String[] args) {
		SpringApplication.run(SpringBootvt03Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		//System.out.println("Hola Coders desde Spring Boot en consola");
		
		LOG.info("Hola Coders desde Spring Boot en consola");
		LOG.warn("Advirtiendo a los coders");
	}

}
