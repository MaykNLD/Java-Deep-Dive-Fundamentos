package Persona_A2;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
	    Persona persona1 = new Persona();
		Persona persona2 = new Persona();
				
		persona2.nombre = "Azucena Luján";
		persona2.apellido = "García";
		persona2.dni = "8569455-J";
		persona2.edad = "no es mayor de edad";
		
		  try (Scanner teclado = new Scanner( System.in )) {
				System.out.print("Nombre: " + persona1.nombre);
		        persona1.nombre=teclado.next();
		        
		        System.out.print("Apellido: " + persona1.apellido);
		        persona1.apellido=teclado.next();
		        
		        System.out.print("DNI: " + persona1.dni);
		        persona1.dni=teclado.next();
		        
		        System.out.print("Edad: ");
		        persona1.edad=teclado.next();
	}
		  System.out.println("Nombre: " + persona2.nombre);
		  System.out.println("Apellido: " + persona2.apellido);
		  System.out.println("DNI: " + persona2.dni);
		  System.out.println("Edad: " + persona2.edad);
  }
}
