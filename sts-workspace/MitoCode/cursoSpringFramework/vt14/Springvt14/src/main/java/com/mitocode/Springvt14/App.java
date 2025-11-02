package com.mitocode.Springvt14;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.mitocode.beans.Ciudad;
import com.mitocode.beans.Persona;

public class App {
	public static void main(String[] args) {
		//accedemos a la lectura del archivo XML.
		//cargamos el archivo de configuracion(el archivo XML)
		//prueba0, prueba inicial...
		//ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		// //Mundo m = appContext.getBean(Mundo.class); //haciendo referencia a la clase
		//Mundo m = (Mundo) appContext.getBean("mundo"); //invocando al apodo
		//System.out.println(m.getSaludo());
				
				
		//cambios/pruebas...
		//prueba1
		//en lugar de la configuracion XML que ya no es necesaria, vamos a acceder a la clase 
		//Java(AppConfig) donde se estan definiendo nuestros beans.
		//Dentro de los parametros, indicamos la clase que contiene la definicion a nuestros beans
		//haciendo una analogia es practicamente como si todo el XML se definiera en un archivo Java.
		/* ApplicationContext appContext = new AnnotationConfigApplicationContext(AppConfig.class);
		Mundo m = (Mundo) appContext.getBean("mundo");
		System.out.println(m.getSaludo()); */
		
		
		//prueba2
		//si tenemos otra clase(mas de una clase) donde tambien necesitamos definir otros beans.
		//aqui en el archivo de configuracion para que reconozca el nuevo bean(AppConfig02)
		//definimos la nueva clase
		/* ApplicationContext appContext = new AnnotationConfigApplicationContext(AppConfig.class, AppConfig02.class);
		Mundo m = (Mundo) appContext.getBean("marte");
		System.out.println(m.getSaludo()); */
		
		
		//prueba3
		//con este metodo lo que estamos haciendo es simplemente reconstruyendo el archivo de
		//configuracion con todos todos los archivos java que contienen los beans.
		//AnnotationConfigApplicationContext appContext = new AnnotationConfigApplicationContext();
		//appContext.register(AppConfig.class);
		//appContext.register(AppConfig02.class);
		//appContext.refresh();
		//Mundo m = (Mundo) appContext.getBean("marte");
		//System.out.println(m.getSaludo());
		
		
		//prueba4,vt06
		//ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		//Persona per = (Persona) appContext.getBean("persona");
		//System.out.println(per.getId() + " " + per.getNombre() + " " + per.getApodo());
		
		
		//prueba5,vt07
		//ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		//Persona per = (Persona) appContext.getBean("persona");
		//System.out.println(per.getId() + " " + per.getNombre() + " " + per.getApodo() + " " + per.getPais().getNombre() );
		
		
		//prueba6,vt08
		//ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		//Persona per = (Persona) appContext.getBean("persona");
		//System.out.println(per.getId() + " " + per.getNombre() + " " + per.getApodo() + " " + per.getPais().getNombre() + " " + per.getPais().getCiudad().getNombre() );
	
		//prueba7,vt09
		//ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		//Persona per = (Persona) appContext.getBean("personaBean");
		//System.out.println(per.getId() + " " + per.getNombre() + " " + per.getApodo() + " " + per.getPais().getNombre() + " " + per.getPais().getCiudad().getNombre() );
	
		
		//prueba7,vt09
		//ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		//Persona per = (Persona) appContext.getBean("personaBean2");
		//System.out.println(per.getId() + " " + per.getNombre() + " " + per.getApodo() + " " + per.getPais().getNombre() + " " + per.getPais().getCiudad().getNombre() );
		
		
		//prueba8,vt10
		//ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		////Persona per = (Persona) appContext.getBean("personaBean2");
		//Persona per = (Persona) appContext.getBean("persona");
		////String nombresCiudades = "";
		////for(Ciudad ciu: per.getPais().getCiudades()) {
		////	nombresCiudades += ciu.getNombre() + "-";
		////}
		////System.out.println(per.getId() + " " + per.getNombre() + " " + per.getApodo() + " " + per.getPais().getNombre() + " " + nombresCiudades );
		//System.out.println(per.getId() + " " + per.getNombre() + " " + per.getApodo() + " " + per.getPais().getNombre() + " " + per.getCiudad().getNombre() );
		
		
		
		//prueba9,vt12
		//ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		//Persona per = (Persona) appContext.getBean("persona");
		//Persona per2 = (Persona) appContext.getBean("persona");
		//per.setId(1);
		//per.setNombre("Jaime");
		//per.setApodo("MitoCode");
		//System.out.println(per.getId() + " " + per.getNombre() + " " + per.getApodo() + " " + per.getPais().getNombre() + " " + per.getCiudad().getNombre() );
		//System.out.println(per2.getId() + " " + per2.getNombre() + " " + per2.getApodo() + " " + per2.getPais().getNombre() + " " + per2.getCiudad().getNombre() );
		////System.out.println(per);
		////System.out.println(per2);
		
		
		
		//prueba10,vt14
		ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		Persona per = (Persona) appContext.getBean("persona");
		Ciudad ciu = (Ciudad) appContext.getBean("ciudad");
		System.out.println( per.getApodo());
		System.out.println( ciu.getNombre());
		//((ConfigurableApplicationContext) appContext).close();
		
		
		
	}
}
