package com.mitocode.springvt25;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.mitocode.beans.Barcelona;
import com.mitocode.beans.Jugador;
import com.mitocode.beans.Juventus;
import com.mitocode.beans.Marca;
import com.mitocode.service.ServiceMarca;

public class App {
	public static void main(String[] args) {
		
		/*
		 * //prueba13,vt22 Scanner sc = new Scanner(System.in);
		 * System.out.println("Elija un equipo: 1- Barcelona 2-Juventus"); int respuesta
		 * = sc.nextInt();
		 * 
		 * //ApplicationContext appContext = new
		 * ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		 * ApplicationContext appContext = new
		 * AnnotationConfigApplicationContext(AppConfig.class); Jugador jug = (Jugador)
		 * appContext.getBean("jugador1");
		 * 
		 * switch (respuesta) { case 1: jug.setEquipo(new Barcelona()); break; case 2:
		 * jug.setEquipo(new Juventus()); break; default: break; }
		 * 
		 * System.out.println(jug.getNombre() + "-" + jug.getEquipo().mostrar() + "-" +
		 * jug.getCamiseta().getNumero() + "-" +
		 * jug.getCamiseta().getMarca().getNombre() );
		 * ////((ConfigurableApplicationContext) appContext).close();
		 */
		
		Marca mar = new Marca();
		mar.setId(2);
		mar.setNombre("Marca2");
		
		ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		
		ServiceMarca sm = (ServiceMarca) appContext.getBean("serviceMarcaImpl");
		Marca mar3 = (Marca) appContext.getBean("marca3");
		
		try {
			//sm.registrar(mar);
			sm.registrar(mar3);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
