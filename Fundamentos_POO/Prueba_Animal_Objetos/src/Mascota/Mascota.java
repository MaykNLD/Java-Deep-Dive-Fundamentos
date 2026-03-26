package Mascota;

import Animal.Animal;
//INTERFAZ MASCOTA
public interface Mascota {
	String getCodigo();
	void hazRuido();
	void come(String comida);
	void peleaCon(Animal contrincante);
}

