package ListTrenLista;

import java.util.ArrayList;
import java.util.List;

public class Tren {

	//atributos
	private static int flota;
	private int id;
	private int linea;
	private List <Vagones> vagones;
	
	//constructor
	public Tren() {
		vagones = new ArrayList<Vagones>();
	}
	
	//get y set
	public static int getFlota() {
		return flota;
	}

	public static void setFlota(int flota) {
		Tren.flota = flota;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getLinea() {
		return linea;
	}

	public void setLinea(int linea) {
		this.linea = linea;
	}

	public List<Vagones> getVagones() {
		return vagones;
	}

	public void setVagones(ArrayList<Vagones> vagones) {
		this.vagones = vagones;
	}
	
	//metodos
	//public void anyadirVagon(Vagones)
	public void anyadirVagon(Vagones vagon) {
		vagones.add(vagon);
	}
	//public void eliminarVagon (int pos)
	public void eliminarVagon (int pos) {
		vagones.remove(pos);
	}
	//public int getNumeroVagones()
	public int getNumeroVagones() {
		return vagones.size();
	}
	//public boolean estaVagonEnMetro(Vagon)
	public boolean estaVagonEnTren(Vagones vagon) {
		return vagones.contains(vagon);
	}
		
	private int generarVagones(int numeroVagones) {
		int aforoMaximo = 0;
		for (int i = 0; i < vagones.size(); i++) {
			aforoMaximo = vagones.get(i).getAforoMaximo();
		}
		return aforoMaximo;
	}

	/*
	   Arrays          List
	 * lenght          size();
	 * =[i]            get(i);
	 * [i]=x           Set(x,i);
	 nota: Set(Conjunto)  set(poner)
	 * */
	
//	public int aforoMaximo() {
//		int aforoMaximo = 0;
//		for (int i = 0; i < vagones.length; i++) {
//			aforoMaximo = aforoMaximo + vagones[i].getAforoMaximo();
//		}
//		return aforoMaximo;
//	}
//		
//	public int pasajerosActuales() {
//		int pasajerosActuales = 0;
//		for (int i = 0; i < vagones.length; i++) {
//			pasajerosActuales = pasajerosActuales + vagones[i].getNumPasajeros();
//		}
//		return pasajerosActuales;
//	}
//
//	public boolean altaOcupacion() {
//		return pasajerosActuales() > (aforoMaximo()*0.6);
//	}
	
}
