package persona;

public class Profesor extends Persona{
	String idprofe;
	String materia;
	
	public Profesor() {
		super();
		this.idprofe = "";
		this.materia = "";
	}
	
	public Profesor(String nombre,int edad,String dni,String idprofe,String materia) {
		super(nombre,edad,dni);
		this.idprofe = idprofe;
		this.materia = materia;
	}
	
	public String getidprofe() {
		return idprofe;
	}
	public String getmateria() {
		return materia;
	}
	
	public void setidprofe(String idprofe) {
		this.idprofe = idprofe;
	}
	public void setmateria(String materia) {
		this.materia = materia;
	}
	
	public void enseñar() {
		System.out.println("El profesor " + getnombre()+ " esta dando clases en la materia de " + getmateria());
	}
	public void evaluar() {
		System.out.println("El profesor con id " + getidprofe() + " dará una evaluación el lunes");
	}
	

}
