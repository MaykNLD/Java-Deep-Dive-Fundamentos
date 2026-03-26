package Gato;

import Animal.Animal;

public class Gato extends Animal {
	
	private String raza;
	
	public Gato (Sexo s, String r) {
		super(s);
		raza = r;
	}
	
	public Gato (Sexo s) {
		super(s);
		raza = "siamés";
	}
	
	public Gato (String r) {
		super(Sexo.HEMBRA);
		raza = r;
	}
	
	public Gato() {
		super(Sexo.HEMBRA);
		raza = "siamés";
	}
	
	public String toString() {
		return super.toString()
				+ "Raza: " + this.raza
				+ "\n*****************\n";
	}
	
	//HACE QUE EL GATO MAULLE
	public void maulla() {
		System.out.println("Miauuuu");
	}
	
	//HACE QUE EL GATO RONRONEE
	public void ronronea() {
		System.out.println("mrrrrr");
	}
	
	//HACE QUE EL GATO COMA
	public void come(String comida) {
		if(comida.equals("pescado")) {
			System.out.println("Hmmmm, gracias");
		} else {
			System.out.println("Lo siento, yo solo como pescado");
		}
	}
	//PONE A PELEAR A DOS GATOS
	public void peleaCon(Gato contrincante) {
		if (this.getSexo() == Sexo.HEMBRA) {
			System.out.println("no me gusta pelear");
		} else {
			if (contrincante.getSexo() == Sexo.HEMBRA) {
				System.out.println("no peleo con gatitas");
			} else {
				System.out.println("ven aquí que te vas a enterar");
			} 
		}
	}
	
}
