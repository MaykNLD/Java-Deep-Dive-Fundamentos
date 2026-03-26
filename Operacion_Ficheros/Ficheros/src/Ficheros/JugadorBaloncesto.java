package Ficheros;

import java.io.Serializable;

public class JugadorBaloncesto implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	//atributos 
	private String dni;
	private String nombre;
	private Posicion posicion;
	
	//constructor	
	public JugadorBaloncesto(String dni, String nombre, Posicion posicion) {
		this.dni = dni;
		this.nombre = nombre;
		this.posicion = posicion;
	}

	public JugadorBaloncesto() {
	}
	
	//get y set
	public String getDni() {
		return dni;
	}
	public String setDni(String dni) {
		return this.dni = dni;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public Posicion getPosicion() {
		return posicion;
	}
	public void setPosicion(Posicion posicion) {
		this.posicion = posicion;
	}
	
	//metodos
	@Override
	public String toString() {
		return "DNI: "+getDni()+"\n"+
				"Nombre: "+getNombre()+"\n"+
				"Posicion: "+getPosicion()+"\n";
	}

}
