package PruebaMascota;

import Animal.Animal.Sexo;
import Gato1.Gato1;
import Mascota.Mascota;
import Perro.Perro;

public class PruebaMascota {

	public static void main(String[] args) {
		
		Mascota garfield = new Gato1(Sexo.MACHO, "34569");
		Mascota lisa = new Gato1(Sexo.HEMBRA, "96059");
		Mascota kuki = new Perro(Sexo.MACHO, "34569");
		Mascota ayo = new Perro(Sexo.HEMBRA, "96059");
		
		System.out.println(garfield.getCodigo());
		System.out.println(lisa.getCodigo());
		System.out.println(kuki.getCodigo());
		System.out.println(ayo.getCodigo());
		garfield.come("pescado");
		lisa.come("hamburguesa");
		lisa.peleaCon((Gato1)garfield);
		ayo.peleaCon((Perro)kuki);
		
		kuki.hazRuido();
		lisa.hazRuido();
		
		lisa.come("pescado");
		kuki.come("pescado");
	}
}
