package Animales;

import java.util.Random;

public class Gato extends Felino implements Mascota {
	//Atributos
	
	//Constructor
		
	//Get y set
	
	//Metodos
	@Override
	public void venAqui() {
		Random random = new Random();
		if (random.nextFloat() > 0.5) {
			System.out.println("¡Allí voy!");	
		} else {
			System.out.println("No... Me quedo.");
		}
	}

}
