package Ejemplo;

public class Ejemplo_4 {

	public static void main(String[] args) {
	
		int x,y;
		x=1;
		y=0;
		
		try {
		    int div=x/y;
		    
			System.out.println("La ejecución no llegará aquí.");
		}
		
		catch(ArithmeticException ex) {
			System.out.println("Has intentado dividir entre o");
		}
		
		System.out.println("Fin del programa");
	}

}
