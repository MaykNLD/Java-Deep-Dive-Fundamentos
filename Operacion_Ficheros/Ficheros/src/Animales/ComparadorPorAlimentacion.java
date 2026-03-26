package Animales;

import java.util. Comparator;

public class ComparadorPorAlimentacion implements Comparator<Mamiferos> {

	@Override
	public int compare(Mamiferos mamifero1, Mamiferos mamifero2) {
		return mamifero1.getAlimentacion().name().compareTo(mamifero2.getAlimentacion().name());
	}

}
