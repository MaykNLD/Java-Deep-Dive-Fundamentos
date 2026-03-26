package Ave;

import Animal.Animal;

public class Ave extends Animal {
	
	public Ave(Sexo s) {
		super(s);
	}
	
	public Ave() {
		super();
	}
	
	//HACE QUE EL AVE SE LIMPIE
	public void aseate() {
		System.out.println("Me estoy limpiando las plumas");
	}
	//HACE QUE EL AVE LEVANTE EL VUELO
	public void vuela() {
		System.out.println("Estoy volando");
	}
}
