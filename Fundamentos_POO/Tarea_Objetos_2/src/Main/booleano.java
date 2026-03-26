package Main;

import java.util.Scanner;

public class booleano {
	public static void main(String[] args) {
    String dato [] = new dato;
    boolean todoCorrecto;
    Scanner teclado = new Scanner(System.in);

    do
    {
        System.out.print("Introduce palabra: ");
        dato = teclado.next();
        todoCorrecto = (dato >= 0 && dato <= 10);
        if (todoCorrecto)
            System.out.println("No es válido!");
    }
    while (todoCorrecto);
    System.out.println("Terminado");
    
    
}
    public static String valorIES (char[] palabra_1, int repite) {			 
			 String palabra_2 = "";
						 
			 if(repite >= 1 && repite <= 3 ) {
				palabra_2 = ("");
										
			 };
			return palabra_2;
	}
}

