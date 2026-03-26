package Gato1;

import Animal.Animal;
import Mascota.Mascota;

public class Gato1 extends Animal implements Mascota{
	
	private String codigo;
	
	public Gato1 (Sexo s, String c) {
		super(s);
		this.codigo = c;
	}
	@Override
	public String getCodigo() {
		return this.codigo;
	}
	//HACE QUE EL GATO EMITA SONIDOS
	@Override
	public void hazRuido() {
		this.maulla();
		this.ronronea();
	}
	//HACE QUE EL GATO MAULLE
	public void maulla() {
		System.out.println("Miauuuu");
	}
	//HACE QUE EL GATO RONRONEA
	public void ronronea() {
		System.out.println("mrrrrr");
	}
	//HACE QUE EL GATO COMA
	public void come(String comida) {
		if (comida.equals("pescado")) {
			super.come(comida);
			System.out.println("Hmmmm, gracias");
		} else {
			System.out.println("Lo siento, yo solo como pescado");
		}
	}
	//PONE A PELEAR AL GATO CONTRA OTRO ANIMAL
	@Override
	public void peleaCon(Animal contrincante) {
		if(this.getSexo() == Sexo.HEMBRA) {
			System.out.println("no me gusta pelear");
		} else {
			if (contrincante.getSexo() == Sexo.HEMBRA) {
				System.out.println("no peleo contra hembras");
			} else {
				System.out.println("ven aquí que te vas a enterar");
			}
		}
	}
}