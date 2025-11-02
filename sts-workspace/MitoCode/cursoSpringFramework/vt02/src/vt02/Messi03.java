package vt02;

public class Messi03 {
	
	//CON INYECCION DE DEPENDENCIAS(INTERFAZ)
	
	private IEquipo equipo;
	
	//EN LUGAR DE PASARLE UNA CLASE EN PARTICULAR EN EL CONSTRUCTOR, AHORA TENEMOS
	//COMO PARAMETRO UNA INTERFAZ, PARA QUE LO QUE SE RECIBA COMO PARAMETRO
	//SEA MAS DINAMICO.
	public Messi03(IEquipo equipo) {
		this.equipo = equipo;
	}
	
	public void setEquipo(IEquipo equipo) {
		this.equipo = equipo;
	}
	
	//EL METODO mostrarEquipo QUE SE CONSERVA IGUAL
	public void mostrarEquipo() {
		equipo.mostrar();
	}
	
	
	//COMO INVOCAR..
	public static void main (String[] args) {
		Messi03 m = new Messi03(new Barcelona02());
		//m.setEquipo(new Barcelona02);
		m.mostrarEquipo();
		
		//Messi03 ms = new Messi03(new Juventus());
		//ms.setEquipo(new Juventus());
		//ms.mostrarEquipo();
		
	}
	

}
