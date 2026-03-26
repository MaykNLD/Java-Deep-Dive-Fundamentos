package Perro;

import Animal.Animal;
import Mascota.Mascota;

public class Perro extends Animal implements Mascota {
	
	private String codigo;
	
	public Perro (Sexo s, String c) {
		super(s);
		this.codigo = c;
	}
	
	@Override
	public String getCodigo() {
		return this.codigo;
	}
	//HACE QUE EL PERRO EMITA SONIDO
	@Override
	public void hazRuido() {
		this.ladra();
	}
	//HACE QUE EL PERRO LADRE
	public void ladra() {
		System.out.println("Gua Gua");
	}
	//HACE QUE EL PERRO COMA
	@Override
	public void come(String comida) {
		if (comida.equals("carne")) {
			super.come(comida);
			System.out.println("Hmmmm, gracias");
		} else {
			System.out.println("Lo siento, yo solo como carne");
		}
	}
	//PONE A PELEAR AL PERRO
	@Override
	public void peleaCon(Animal contrincante) {
		if (contrincante.getClass().getSimpleName().equals("Perro")) {
			System.out.println("ven aquí que te vas a enterrar");
		} else {
			System.out.println("no me gusta pelear");
		}
	}
}
