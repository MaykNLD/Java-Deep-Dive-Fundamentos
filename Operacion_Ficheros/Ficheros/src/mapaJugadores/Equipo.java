package mapaJugadores;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Equipo {

	//ATRIBUTOS
	private Map <String, JugadorBaloncesto> lstJugadores = new LinkedHashMap<>();

	//CONSTRUCTOR
	public Equipo() {	
	}
	
	//GET Y SET
	public Map <String, JugadorBaloncesto> getJugadores() {
		return lstJugadores;
	}

	public void setJugadores(Map <String, JugadorBaloncesto> jugadores) {
		this.lstJugadores = jugadores;
	}
	
	//METODOS
	//anyadir datos de jugadores
	public boolean anyadirJugador(JugadorBaloncesto jugador) {
		lstJugadores.put(jugador.getDni(), jugador);
//		System.out.println(jugadores);
		return lstJugadores.get(jugador.getDni()) == null? true : false;
	}
	
	//leer datos de jugador
	public JugadorBaloncesto datos(String dni) {
		 return lstJugadores.get(dni);
	}
	
	//actualizar datos
	public boolean actualizar(String dni, JugadorBaloncesto jugador) {
		lstJugadores.put(dni, jugador);
//		return jugadores.get(jugador.getDni()) != null? true : false;
//		System.out.println(jugadores.keySet());
		return lstJugadores.containsKey(dni)? false : true;
	} 
	
	//borrar con DNI
	public boolean borrar(String dni){
		
		if(lstJugadores.containsKey(dni)) {
			lstJugadores.remove(dni);
			return false;
		}
//		return true;
		
		return  lstJugadores != null? true : false;
//		return jugadores.containsKey(dni)? false : true; //devuelve falso porque no existe
	} 
	
	public boolean borrar(JugadorBaloncesto jugador){
		lstJugadores.remove(jugador.getDni());

		return  lstJugadores != null? true : false;
//		return jugadores.containsValue(jugador);//devuelve falso porque no existe
	} 
	
	public Set<JugadorBaloncesto> consultaXPosicion(Posicion posicion){
		Set<JugadorBaloncesto> judadorPosicion = new TreeSet<JugadorBaloncesto>();
		for(JugadorBaloncesto jugadorB : lstJugadores.values()) {
//			if(jugadorB.equals(judadorPosicion)) {
//				judadorPosicion.add(jugadorB);
//			}
		}
		return judadorPosicion;
	}
	
	//guardar
	public void guardarJugadoresBinario() {
	}
	//leer
	public void leerJugadoresBinario() {
	}
}
