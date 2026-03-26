package Ejemplos_2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejemplo_2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
        int A ,B,resultado;
        
        try {
        	System.out.println("Introduce número ");
        	A=teclado.nextInt();
        	
        	System.out.println("Introduce número ");
        	B=teclado.nextInt();
        	
        	resultado = A/B;
        	System.out.println(A+"/"+B+"="+resultado);
        }
        
	    catch (InputMismatchException mishi) {
         System.out.println("Valor introducido incorrecto");
         mishi.printStackTrace();             
        }
        
        catch (ArithmeticException mishi) {
         System.out.println("División entre cero: " + mishi); 
         mishi.printStackTrace(); 
         }
     
        System.out.println("Fin del programa");
    }
	
}
