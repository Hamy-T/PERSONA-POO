package persona;

public class Empleado extends Persona{
	String codigoempleado;
	double salario;
	
	public Empleado() {
		super();
		this.codigoempleado = "";
		this.salario = 0.0;
	}
	
	public Empleado(String nombre,int edad,String dni,String codigoempleado, double salario) {
		super(nombre,edad,dni);
		this.codigoempleado = codigoempleado;
		this.salario = salario;
	}
	
	public String getcodigoempleado() {
		return codigoempleado;
	}
	public double getsalario() {
		return salario;
	}
	
	public void setcodigoempleado(String codigoempleado) {
		this.codigoempleado = codigoempleado;
	}
	public void setsalario(double salario) {
		this.salario = salario;
	}
	
	public void trabajar() {
		System.out.println("La persona que tenga este código de empleado " + getcodigoempleado() + ", es el empleado del mes");
	}
	public void recibirsalario() {
		System.out.println(getnombre() + " ha recibido su primer salario de Q" + getsalario());
	}

}
