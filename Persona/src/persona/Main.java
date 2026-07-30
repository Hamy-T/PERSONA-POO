package persona;

public class Main {

	public static void main(String[] args) {
		Persona person = new Persona("Pepito",21,"03333");
		person.comer();
		person.dormir();
		
		System.out.println("----------------------------");
		
		Estudiante alumno = new Estudiante("Samu",16,"00001", "1234","Bachillerato");
		alumno.estudiar();
		alumno.presentarexamen();
		
		System.out.println("----------------------------");
		
		Empleado emp = new Empleado("Sebastian",20,"12345","111",2500);
		emp.trabajar();
		emp.recibirsalario();
		
		System.out.println("----------------------------");
		
		Profesor profe = new Profesor("Cristian",21,"56789","0101","Matemática");
		profe.enseñar();
		profe.evaluar();
		
		System.out.println("----------------------------");
		
		Doctor doc = new Doctor("Simi",40,"90909","CP-98765","Pediatría");
		doc.diagnosticar();
		doc.recetar();

	}

}
