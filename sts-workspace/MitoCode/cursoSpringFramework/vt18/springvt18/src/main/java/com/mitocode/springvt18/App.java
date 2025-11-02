package com.mitocode.springvt18;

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
		
		//prueba11,vt18
		ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		
		//Jugador jug = (Jugador) appContext.getBean("messi");
		//System.out.println(jug.getNombre() + "-" + jug.getEquipo().mostrar());
		
		//Barcelona bar = (Barcelona) appContext.getBean("barcelona");
		//System.out.println(bar.mostrar());
		
		//Juventus juv = (Juventus) appContext.getBean("juventus");
		//System.out.println(juv.mostrar());

		//IEquipo bar = (IEquipo) appContext.getBean("juventus");
		//System.out.println(bar.mostrar());
		
		IEquipo bar = (IEquipo) appContext.getBean("barcelona");
		System.out.println(bar.mostrar());
		
		////((ConfigurableApplicationContext) appContext).close();
		
	}
}
