package Pinguino;

import Ave.Ave;

public class Pinguino extends Ave{
	
	public Pinguino() {
		super();
	}
	
	public Pinguino(Sexo s) {
		super(s);
	}
	
	//EL PINGUINO SE SIENTE TRISTE
	@Override
	public void vuela() {
		System.out.println("No puedo volar");
	}
}
