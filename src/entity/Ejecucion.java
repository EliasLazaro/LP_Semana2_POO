package entity;

public class Ejecucion {
	//Metodo donde inicia la ejecucion 
	public static void main(String[] args) {
		
		//Vamos a crea 1 objeto Cliente
		Cliente objCliente1 = new Cliente("1", "Elias","7843563");
		Cliente objCliente2 = new Cliente("2", "Solano", "8453045");
		Cliente objCliente3 = new Cliente("3", "Susana", "23740234");
		Cliente objCliente4 = new Cliente();
		objCliente4.setId("4");
		objCliente4.setNombre("Carolina");
		objCliente4.setDni("49875345");
		
		System.out.println("Cliente 1");
		System.out.println("ID" + objCliente1.getId());
		System.out.println("Nombre" + objCliente1.getNombre());
		System.out.println("DNI" + objCliente1.getDni());

	}

}
