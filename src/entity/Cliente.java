package entity;

public class Cliente extends Persona{
	
	//atributos
	private String dni;
	
	//Constructores
	public Cliente() {}
	


	public Cliente(String id, String nombre, String dni) {
		super(id, nombre);
		this.dni = dni;
	}
//Metodo GET
	public String getDni() {
		return dni;
	}
//Metodo SET
	public void setDni(String dni) {
		this.dni = dni;
	}

}
