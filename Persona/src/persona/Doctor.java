package persona;

public class Doctor extends Persona{
	String cedulaprofesional;
	String especialidad;
	
	public Doctor() {
		super();
		this.cedulaprofesional = "";
		this.especialidad = "";
	}
	
	public Doctor(String nombre,int edad,String dni,String cedulaprofesional,String especialidad) {
		super(nombre,edad,dni);
		this.cedulaprofesional = cedulaprofesional;
		this.especialidad = especialidad;
	}
	
	public String getcedulaprofesional() {
		return cedulaprofesional;
	}
	public String getespecialidad() {
		return especialidad;
	}
	
	public void setcedulaprofesional(String cedulaprofesional) {
		this.cedulaprofesional = cedulaprofesional;
	}
	public void setespecialidad(String especialidad) {
		this.especialidad = especialidad;
	}
	
	public void diagnosticar() {
		System.out.println("El doctor " + getnombre() + " tiene la especialidad en el área de " + getespecialidad() + " y ha diagnosticado una lesión severa a su último paciente");
	}
	public void recetar() {
		System.out.println("La cedula del Doctor es " + getcedulaprofesional() + " y ha recetado al paciente más reciente reposo absoluto");
	}
	

}
