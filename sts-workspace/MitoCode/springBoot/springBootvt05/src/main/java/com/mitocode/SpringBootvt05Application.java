package com.mitocode;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.mitocode.service.IPersonaService;

@SpringBootApplication
public class SpringBootvt05Application implements CommandLineRunner {
	
	private static Logger LOG = LoggerFactory.getLogger(SpringBootvt05Application.class);
	@Autowired
	private IPersonaService service;

	public static void main(String[] args) {
		SpringApplication.run(SpringBootvt05Application.class, args);
	}

	
	@Override
	public void run(String... args) throws Exception {
		service.registrar("Mitocode");
		
	}
	
}
