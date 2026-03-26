package ListTrenLista;

import java.util.Random;

public class Vagones {
	//enum
	public enum TipoTamanyo {SIMPLE, DOBLE};
	//atributos
	private int id;
	private int aforoMaximo;
	private int numPasajeros;
	private TipoTamanyo tipo;
	private static int numeroVagon = 1;
	
	//metodos

	public Vagones(int id) {
		this.id = numeroVagon + id;
		Random r = new Random();
		this.numPasajeros = r.nextInt(60);
		if (this.numPasajeros > 30) {
			this.tipo = TipoTamanyo.DOBLE;
			this.aforoMaximo = 60;
		}else {
			this.tipo = TipoTamanyo.SIMPLE;
			this.aforoMaximo = 30;
		}
		numeroVagon++;
	}
	/**
	 * CONSTRUCTOR SIN MEJORA USADO EN LA CLASE TEST
	 */
	public Vagones (int id, int aforoMaximo, int numPasajeros, TipoTamanyo tipoTama) {
		this.id = id;
		this.aforoMaximo = aforoMaximo;
		this.numPasajeros = numPasajeros;
		this.tipo = tipoTama;
	}
	
	
	public TipoTamanyo getTipo() {
		return tipo;
	}

	
	public void setTipo(TipoTamanyo tipo) {
		this.tipo = tipo;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setAforoMaximo(int aforoMaximo) {
		this.aforoMaximo = aforoMaximo;
	}

	public void setNumPasajeros(int numPasajeros) {
		this.numPasajeros = numPasajeros;
	}

	public int getAforoMaximo() {
		return aforoMaximo;
	}
	
	public int getNumPasajeros() {
		return numPasajeros;
	}
	
	public int getId() {
		return id;
	}

}
