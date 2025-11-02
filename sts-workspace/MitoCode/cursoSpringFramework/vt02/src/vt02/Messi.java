package vt02;

public class Messi {

	//SIN INYECCION DE DEPENDENCIAS
	Barcelona bar = new Barcelona();//ESTA ES SU DEPENDENCIA
	
	public void mostrarEquipo() {
		bar.mostrar();//INVOCA AL METODO mostrar() DE LA CLASE BARCELONA
	}
	
	public static void main (String[] args) {
		Messi m = new Messi();
		m.mostrarEquipo();
	}
}
