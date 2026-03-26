package Animales;

import java.util.Random;

public class Perro extends Mamiferos implements Mascota, Entrenado {

	//Atributos
	private String raza;
	
	//Constructor
	public Perro(String raza) {
		this.raza = raza; 
	}
	
	//Get y set
	public String getRaza() {
		return raza;
	}
	
	//Metodos
	public void diAlgo() {
		System.out.println("Guau!");
	}

	@Override
	public void venAqui() {
		System.out.println("¡Allí voy!");	
	}

	@Override
	public void hasteElMuerto() {
		System.out.println("Estoy morido.");
	}

	@Override
	public void sentado() {
		System.out.println("Me sente.");
	}
}
