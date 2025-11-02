package com.mitocode.beans;

import com.mitocode.interfaces.IEquipo;

/*import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Required;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.mitocode.interfaces.IEquipo;*/

//@Component("messi")
public class Jugador {
	
	/*
	 * private int numero;
	 * 
	 * @Value("messi lionel") private String nombre;
	 * 
	 * @Autowired //@Qualifier("barcelonaQualifier") private IEquipo equipo;
	 * 
	 * public int getNumero() { return numero; } public void setNumero(int numero) {
	 * this.numero = numero; } public String getNombre() { return nombre; }
	 * 
	 * //@Required public void setNombre(String nombre) { this.nombre = nombre; }
	 * public IEquipo getEquipo() { return equipo; }
	 * 
	 * //@Required public void setEquipo(IEquipo equipo) { this.equipo = equipo; }
	 */
	
	private int id;
	private String nombre;
	private IEquipo equipo;
	private Camiseta camiseta;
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
	public IEquipo getEquipo() {
		return equipo;
	}
	public void setEquipo(IEquipo equipo) {
		this.equipo = equipo;
	}
	public Camiseta getCamiseta() {
		return camiseta;
	}
	public void setCamiseta(Camiseta camiseta) {
		this.camiseta = camiseta;
	}
	
	
}
