package com.mitocode.app;

import com.mitocode.model.Persona;

public class App {

	public static void main(String[] args){
		
		Persona per = new Persona();
		per.setId(1);
		per.setNombres("mitoCode");
		per.setEdad(27);
		//System.out.println(per.getId() + " " + per.getNombres());
		
		System.out.println(per.toString());
		
	}
	
	
	
}
