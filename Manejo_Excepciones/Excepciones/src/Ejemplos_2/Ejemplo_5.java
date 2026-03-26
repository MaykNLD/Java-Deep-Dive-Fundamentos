package Ejemplos_2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejemplo_5 {

public static void main(String[] args) throws Exception{
        
        Scanner teclado = new Scanner(System.in);
        int num;        

        for(int i = 0; i < 5; i++) {
            try {
            	System.out.println("--DAME NÚMEROS ENTEROS--");
            	
                System.out.print("Dame positivo: ");
                num = teclado.nextInt();
                imprimePositivo(num);
                
                System.out.print("Dame negativo: ");
                num = teclado.nextInt();
                imprimeNegativo(num);
                
                System.out.print("\n");
            }
            catch(InputMismatchException mishi) {
                System.out.println("Valor incorrecto");
                teclado.nextLine();                
            }
            catch(Exception mishi) {
                System.out.println(mishi);            
            } 
        }
    }
    
    static void imprimePositivo(int posi) throws Exception {
        if(posi < 0) {
            throw new Exception ("No has introducido un número positivo");
        }
        
        System.out.println("El número positivo es: " + posi);        
    }
    
    static void imprimeNegativo(int hastaquenono) throws Exception {
        if(hastaquenono >= 0) {
            throw new Exception("No has introducido un número negativo");
        }
        
        System.out.println("El número negativo es: " + hastaquenono);
    }
}
