package persona;

public class Estudiante extends Persona{
	String carnet;
	String carrera;
	
	public Estudiante() {
		super();
		this.carnet = "";
		this.carrera = "";
	}
	
	public Estudiante(String nombre,int edad,String dni,String carnet,String carrera) {
		super(nombre,edad,dni);
		this.carnet = carnet;
		this.carrera = carrera;
	}
	
	public String getcarnet() {
		return carnet;
	}
	public String getcarrera() {
		return carrera;
	}
	public void setcarnet(String carnet) {
		this.carnet = carnet;
	}
	public void setcarrera(String carrera) {
		this.carrera = carrera;
	}
	
	public void estudiar() {
		System.out.println("El alumno " + getnombre() + " de la carrera de " + getcarrera() + " estudiará antes del examen");
		
	}
	
	public void presentarexamen() {
		System.out.println("El alumno " + getnombre() + " no podra evaluarse sin su carnet: " + getcarnet());
	}
	

}
