package com.mitocode.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.mitocode.beans.Mundo;

public class App {

	public static void main(String[] args) {
		//Mundo m = new Mundo();
		//m.getSaludo();
		
		
		
		
		//accedemos a la lectura del archivo XML.
		//cargamos el archivo de configuracion(el archivo XML)
		ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		
		//Mundo m = appContext.getBean(Mundo.class); //haciendo referencia a la clase
		Mundo m = (Mundo) appContext.getBean("mundo"); //invocando al apodo
		
		System.out.println(m.getSaludo());
		
	}

}
