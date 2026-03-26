package Ejemplos_2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejemplo_1 {

public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
       
        int num;       
        
        try {
            System.out.print("Esribe un número entero: ");
            num = teclado.nextInt();
            
            System.out.println("Número dado: " + num); 

        }
        catch(InputMismatchException mishi) {
            System.out.println("No se ha introduccido un número entero");
            mishi.printStackTrace();            
        }
        
        System.out.println("Fin del programa");
        teclado.close();
    }    

}
