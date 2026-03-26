package Ejemplo;

public class Ejemplo_1 {
	/*Como primer encuentro con las excepciones, vamos a ejecutar el siguiente programa. En él vamos
	a forzar una excepción al intentar dividir un número entre 0:*/
	public static void main(String[] args) {
		int div,x ,y;
		
		x=3;
		y=0;
		
		div = x/y;
		
		System.out.println("El resultado es: "+div);
	}

}
