package vt02;

public class Main {

	//DESDE ESTA CLASE SE DEBEN INSTANCIAR Y PROBAR TODOS LOS CASOS
	public static void main (String[] args) {
		Messi03 m = new Messi03(new Barcelona02());
		//m.setEquipo(new Barcelona02());
		m.mostrarEquipo();
		
		Messi03 ms = new Messi03(new Juventus());
		//ms.setEquipo(new Juventus());
		ms.mostrarEquipo();
	}
	
}
