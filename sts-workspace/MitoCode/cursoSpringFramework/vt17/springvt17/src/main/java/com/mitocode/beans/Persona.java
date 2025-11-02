package com.mitocode.beans;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Persona implements InitializingBean, DisposableBean {
	private int id;
	private String nombre;
	private String apodo;
	private Pais pais;
	private Ciudad ciudad;
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) { 
		this.id = id; 
	}
	
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) { 
		this.nombre = nombre; 
	}
	
	
	public String getApodo() {
		return apodo;
	}
	public void setApodo(String apodo) { 
		this.apodo = apodo; 
	}
	
	
	public Pais getPais() {
		return pais;
	}
	public void setPais(Pais pais) {
		this.pais = pais;
	}

	public Ciudad getCiudad() {
		return ciudad;
	}

	public void setCiudad(Ciudad ciudad) {
		this.ciudad = ciudad;
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("AFTER PERSONA");	
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("DESTROY PERSONA");
	}
	
	
}
