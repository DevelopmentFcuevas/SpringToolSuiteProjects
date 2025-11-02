package com.mitocode.beans;

import org.springframework.beans.factory.annotation.Value;

public class Mundo {
	
	//la anotacion @Value carga un valor por defecto.
	@Value("Hola Mundo!")
	private String saludo;

	public String getSaludo() {
		return this.saludo;
	}

	public void setSaludo(String saludo) {
		this.saludo = saludo;
	}

}
