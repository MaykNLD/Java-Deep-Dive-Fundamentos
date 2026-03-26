package Ejemplo;

public class Ejempo_2 {

	public static void main(String[] args) {
		/*A continuación vamos a forzar una excepción de conversión, para ello vamos a intentar pasar a
        entero una cadena que no sólo lleva caracteres numéricos:*/

		String cadena = "56s";
		int num;
		
		num=Integer.parseInt(cadena);
		
		System.out.println("El número es: "+num);
		
	}

}
