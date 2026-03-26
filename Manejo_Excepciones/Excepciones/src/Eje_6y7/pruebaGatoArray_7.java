package Eje_6y7;

import java.util.ArrayList;
import java.util.Scanner;

public class pruebaGatoArray_7 {
	
    public static void main(String[] args) {
        
    	 ArrayList<Gato> listaMishis = new ArrayList<Gato>();
	        
	        Scanner teclado = new Scanner(System.in);
	        
	        String nombre = "";
	        int edad = 0;
	        Gato aux;
	        
	        do {            
	            try {
	            	aux = new Gato(nombre, edad);
	            	
	                System.out.print("Dame nombre del gato: ");
	                nombre = teclado.nextLine();
	                aux.setNombre(nombre);
	                
	                System.out.print("Dame edad del gato: ");
	                edad = teclado.nextInt();
	                teclado.nextLine();
	                aux.setEdad(edad);
	          
	                listaMishis.add(aux);
	                
	            }
	            catch(Exception elmishi) {
	                System.err.println(elmishi);                
	            }
	            
	        }while(listaMishis.size()<5);

	        System.out.print("\n");
	        System.out.println("        --LISTA DE LOS MISHIS--   ");
	        
	        for(int i = 0; i < listaMishis.size(); i++) {
	            Gato mishu = listaMishis.get(i);
	            System.out.println("Gato "+i);
	            mishu.imprimir();
	        }        
	    }    
	}
