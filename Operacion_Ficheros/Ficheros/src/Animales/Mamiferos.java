package Animales;

import java.util.Random;

	/**
	 * Un ejemplo de clase de una clase abstracta,
	 * es decir, que aunque no tenga objetos instanciados
	 * nos vale de base con los animales mamiferos
	 * 
	 * Por ejemplo, la clase {#link Anmales.Felino Felino} es una clase que
	 * hereda de esta clase
	 * 
	 * @author Michael
	 * @version 1.0
	 * 
	 * @see Animales.Felino#diAlgo() Un metodo interesante de la clase Felino
	 */
	/* @deprecated No usar mas Mamifero, hay que usar Felino*/

//Comparable<> or Comparator<>
public abstract class Mamiferos implements Comparable<Mamiferos>{

	/**
	 * 
	 * @author Michael
	 *
	 */
	enum TipoNacimiento {OVIPARO, VIVIPARO};
	enum TipoComida {HERVIBORO, CARNIVORO, OMNIVORO};

	/**
	 * 
	 */
	private int patas;
	private TipoNacimiento nacimiento = TipoNacimiento.VIVIPARO;
	protected TipoComida alimentacion = TipoComida.OMNIVORO;
	
	/**
	 * Descipcion de una constante
	 */
	public static final String EJEMPLO_DE_CONSTANTE = "Soy una constante";
	
	/**
	 * @deprecated Usar la funcion Mamifero(patas, pelaje)
	 * @param patas
	 */
	public Mamiferos(int patas) {
		this.patas = patas;
	}
	
	public Mamiferos() {
		this.patas = 4;
	}

	public void queComes() {
		System.out.println("Soy "+alimentacion.name());
	}
	/**
	 * 
	 * @param alimentacion
	 */
	protected void setAlimentacio(TipoComida alimentacion) {
		this.alimentacion = alimentacion;
	}
	/**
	 * 
	 * @return
	 */
	public TipoComida getAlimentacion() {
		return this.alimentacion;
	}
	
	public int getPatas() {
		return this.patas;
	}
	
	public abstract void diAlgo();
	
	@Override
	public int compareTo(Mamiferos otroMamifero) {
		return this.patas - otroMamifero.getPatas();
	}
}
