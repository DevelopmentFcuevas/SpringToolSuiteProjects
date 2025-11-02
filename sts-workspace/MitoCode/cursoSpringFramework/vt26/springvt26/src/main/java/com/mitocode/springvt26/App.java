package com.mitocode.springvt26;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.mitocode.beans.Equipo;
import com.mitocode.beans.Jugador;
import com.mitocode.beans.Marca;
import com.mitocode.service.ServiceJugador;
import com.mitocode.service.ServiceMarca;

public class App {
	public static void main(String[] args) {
		//desde aqui ejecutamos la aplicacion
		//vamos a probar las capas(Service, Repository) de manera sencilla.
		
		/*
		 Imaginense una aplicacion con una estructura que tiene lo sgte:
		 Ya llenaron los datos, quizas en un combo, seleccionaron la marca, ingresaron el nombre
		 y esto es lo que tienen en el transfondo, tienen ya el objeto(Marca) lleno.
		 Este objeto hay que pasarselo a la Capa de "Servicios"
		 La capa de "Servicios" se lo va a pasar a la Capa de Datos(DAO).
		 La Capa de Datos(DAO) va a ser la logica para poder hacer la insercion en la BD. Hace la
		 inyeccion con Spring, y hace la insercion normal como la que nosotros estamos
		 acostumbrados o conocemos.
		 Entonces hay que leer primero el archivo de configuracion XML.
		 
		 Para que Spring pueda reconocer la capa de @Service, es necesario indicar un tag en el
		 archivo XML de context: <context:component-scan>
		 
		 */
		
		
		////esta parte tambien se puede definir en un bean en el archivo XML
		//Marca mar = new Marca();
		//mar.setId(2);
		//mar.setNombre("Marca2");
		////se probo con bean id=marca3
		
		
		//leemos el archivo XML
		ApplicationContext appContext = new ClassPathXmlApplicationContext("com/mitocode/xml/beans.xml");
		
		//ahora debemos leer el servicio
		//vas a leer la implementacion serviceMarcaImpl
		//ServiceMarca sm = (ServiceMarca) appContext.getBean("serviceMarcaImpl");
		ServiceJugador sm = (ServiceJugador) appContext.getBean("serviceJugadorImpl");
		
		//llama al que esta en el beans.xml
		Marca mar3 = (Marca) appContext.getBean("marca3");
		
		Equipo eq1 = (Equipo) appContext.getBean("equipo1");
		
		Jugador jugador = (Jugador) appContext.getBean("jugador1");
		
		
		//dentro del bloque try/catch vamos a operar el registrar(), y le pasamos nuestra 
		//variable, nuestro objeto "Marca".
		try {
			//sm.registrar(mar);//del objeto instanciado y seteado arriba
			
			//sm.registrar(mar3);//del archivo de configuraciones XML
			
			sm.registrar(jugador);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
}

