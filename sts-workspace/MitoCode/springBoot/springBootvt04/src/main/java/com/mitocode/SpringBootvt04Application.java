package com.mitocode;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.mitocode.service.IPersonaService;
import com.mitocode.service.PersonaServiceImpl;

@SpringBootApplication
public class SpringBootvt04Application implements CommandLineRunner{

	private static Logger LOG = LoggerFactory.getLogger(SpringBootvt04Application.class);
	@Autowired
	private IPersonaService service;
	
	public static void main(String[] args) {
		SpringApplication.run(SpringBootvt04Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		//System.out.println("Hola Coders desde Spring Boot en consola");
		
		//LOG.info("Hola Coders desde Spring Boot en consola");
		//LOG.warn("Advirtiendo a los coders");
		
		//desde aqui podemos crear una instancia de service
		//service = new PersonaServiceImpl();//al usar la Anotacion @Autowired ya no necesitamos instanciar
		service.registrar("Mitocode");
		
		/*
		 En teoria, lo que deberia pasar... es que esta palabla "Mitocode" viaje: 
		 Primero a la Capa Service(com.mitocode.service/PersonaServiceImpl.java)
		 Y luego la Capa Service haga como un puente y la direccione a 
		 la Capa Repository(com.mitocode.repository/PersonaRepoImpl.java) y la 
		 Capa Repo haga la implementacion con la logica que hemos definido en 
		 PersonaRepoImpl.java
		 
		 Estamos pasando de la Clase que ejecuta el programa que es la que contiene el metodo main
		 a Service y de Service a Repository
		 APP -> Service -> Repository
		 */
	}
	
}
