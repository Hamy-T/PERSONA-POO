package persona;

public class Persona {
	String nombre;
	int edad;
	String dni;
	
	public Persona() {
		this.nombre = "";
		this.edad = 0;
		this.dni = "";
	}
	
	public Persona(String nombre,int edad,String dni) {
		this.nombre = nombre;
		this.edad = edad;
		this.dni = dni;
	}
	
	public String getnombre() {
		return nombre;
	}
	public int getedad() {
		return edad;
	}
	public String getdni() {
		return dni;
	}
	
	public void setnombre(String nombre) {
		this.nombre = nombre;
	}
	public void setedad(int edad) {
		this.edad = edad;
	}
	public void setdni(String dni) {
		this.dni = dni;
	}
	
	public void comer() {
		System.out.println(getnombre() + " está comiendo una rica carnita yumi yumi");
	}
	
	public void dormir() {
		System.out.println("la edad de " + getnombre() + " es de " + getedad() + " años, su DNI es " + getdni() + " y en este momento esta durmiendo zzzz...");
	}

}
