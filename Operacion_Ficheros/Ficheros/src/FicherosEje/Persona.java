package FicherosEje;

import java.io.Serializable;

public class Persona implements Serializable {
  
	//atributos
	private static final long serialVersionUID = 1L;
	private String dni;
    private String nombre;
    private int edad;
 
    //constructor
    public Persona() {
    	
    }
    
    public Persona(String dni, String nombre, int edad) {
		this.dni = dni;
		this.nombre = nombre;
		this.edad = edad;
	}

    //get y set
	public String getDni() {
        return dni;
    }
 
    public void setDni(String dni) {
        this.dni = dni;
    }
 
    public String getNombre() {
        return nombre;
    }
 
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
 
    public int getEdad() {
        return edad;
    }
 
    public void setEdad(int edad) {
        this.edad = edad;
    }
 
    //metodos
    @Override
    public String toString() {
    	return "DNI: " + dni + ". Nombre: " + nombre + ". Edad: " + edad;
    }
}