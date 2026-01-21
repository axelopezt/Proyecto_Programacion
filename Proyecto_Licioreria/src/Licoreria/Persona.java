package Licoreria;

public class Persona {
	String nombre, apellido, DNI;

	protected Persona() {
		
	}

	protected Persona(String nombre, String apellido, String dNI) {
		this.nombre = nombre;
		this.apellido = apellido;
		DNI = dNI;
	}
	
	
	
	
//Get and set//
	
	protected String getNombre() {
		return nombre;
	}

	protected void setNombre(String nombre) {
		this.nombre = nombre;
	}

	protected String getApellido() {
		return apellido;
	}

	protected void setApellido(String apellido) {
		this.apellido = apellido;
	}

	protected String getDNI() {
		return DNI;
	}

	protected void setDNI(String dNI) {
		DNI = dNI;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
