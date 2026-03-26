package Ejemplo;

public class Ejemplo_3 {

	public static void main(String[] args) {
		/*En este ejemplo vamos a forzar una excepción de límites del vector, para ello vamos a crear un
        vector e intentar acceder a una posición que no existe:*/
		int v[]= {1,2,3};
		int elem;
		
		elem=v[5];
		
		System.out.println("El elemento es: "+elem);
	}

}
