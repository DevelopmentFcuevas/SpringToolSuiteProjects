package com.mitocode.springvt20;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.mitocode.beans.Barcelona;
import com.mitocode.beans.Ciudad;
import com.mitocode.beans.Jugador;
import com.mitocode.beans.Juventus;
import com.mitocode.beans.Persona;
import com.mitocode.interfaces.IEquipo;

public class App {
	public static void main(String[] args) {
		
		//prueba12,vt19
		ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		
		//IEquipo bar = (IEquipo) appContext.getBean("barcelona");
		//System.out.println(bar.mostrar());
		
		Jugador jug = (Jugador) appContext.getBean("messi");
		System.out.println(jug.getNombre() + jug.getEquipo().mostrar());
		
		////((ConfigurableApplicationContext) appContext).close();
		
	}
}
