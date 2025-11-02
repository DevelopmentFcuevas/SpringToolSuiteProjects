package vt02;

public class Messi02 {

	//CON INYECCION DE DEPENDENCIAS(SIMPLE)
	private Barcelona barcelona;
	
	
	//INSTANCIACION MAS DINAMICA POR MEDIO DEL CONSTRUCTOR
	public Messi02(Barcelona bar) {
		this.barcelona = bar;
	}
	
	//APARTE DEL CONSTRUCTOR POR EL METODO SETBARCELONA
	public void setBarcelona(Barcelona barcelona) {
		this.barcelona = barcelona;
	}
	
	//SON DOS MANERAS DINAMICAS DE HACER INYECCION DE DEPENDENCIAS, A TRAVES
	//DEL CONSTRUCTOR O A TRAVES DEL METODO SET.
	
	public void mostrarEquipo() {
		barcelona.mostrar();//INVOCA AL METODO mostrar() DE LA CLASE BARCELONA
	}
	
	
	//COMO INVOCAR..
	public static void main (String[] args) {
		Messi02 m = new Messi02(new Barcelona());
		m.mostrarEquipo();
	}
		
}
