package Ejemplos_2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejemplo_3 {

public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        
        double[] vector = new double[5];       
        
        
        for(int i = 0; i < vector.length; i++) {
            try {            
                System.out.print("Dame posición ["+ i+"]: ");
                vector[i] = teclado.nextDouble();
            }
            catch(InputMismatchException mishi) {
                System.out.println("Valor incorrecto. Vuelve a introducir el valor.");
                mishi.printStackTrace(); 
                teclado.nextLine();
                i--;
            }             
        }
        
        mostrarVector(vector);     
    }
    
    public static void mostrarVector(double[] v) {
       System.out.print("Vector [ ");

        for(int j = 0; j < v.length; j++) {
        	
            System.out.print(v[j] + ", ");
        }
        System.out.println("]"); 
    }
    
}
