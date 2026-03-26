package Ejemplos_2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejemplo_4 {

	public static void main(String[] args) {
   
		Scanner teclado = new Scanner (System.in);
        
        int N = (int)(Math.random() * 100 + 1);
        int[] vector = new int[N];
        
        for(int i = 0; i < N; i++)
        {
            vector[i] = (int)(Math.random() * 10 + 1);
        }
        
        int num = 0;
        
        do{
            try
            {
                System.out.println("Dame posición del vector: (para salir introduce un número negativo)");
                num = teclado.nextInt();
                System.out.println("Vector: " + vector[num]);  
                teclado.nextLine();                
            }
            catch(InputMismatchException mishi)
            {
                System.out.println("Valor incorrecto (Solo números enteros)");
                teclado.nextLine();                
            }
            catch(ArrayIndexOutOfBoundsException mishi) 
            {
                if(num >= 0)
                {
                    System.out.println("Posición fuera de los límites del vector");   
                }                        
            }                    
            
        } while(num >= 0);
        
        System.out.println("Has salido del programa");
             
    }    
}

