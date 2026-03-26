package Main;

import java.util.Scanner;
import Articulo.*;

public class Main {

	public static void main(String[] args) {
		Articulo art1 = new Articulo("Pijamas", 10, 21, 10, 4, 0);
		Articulo art2 = new Articulo("Pasaje de avión", 750.65, 0, 10, 4, 0);
		Articulo art3 = new Articulo("Libro de economia", 65.23, 0, 0, 4, 0);
			
		
		int iva;
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("1. Iva general (21%)");
		System.out.println("2. Iva reducido (10%)");
		System.out.println("3. Iva super reducido (4%)");
		
		System.out.print("Elige una iva: ");
		iva=teclado.nextInt();
	
		switch(iva) {
		
		case 1:
			System.out.println(art1.getNombre() + " - Precio: " + art1.getPrecio() + "€" + " - IVA: " + art1.getIva_general() +"%"+ " - PVP: " + art1.precioIvaGeneral() + "€");
			break;
		case 2:
			System.out.println(art2.getNombre() + " - Precio: " + art2.getPrecio() + "€" + " - IVA: " + art2.getIva_reducido() +"%"+ " - PVP: " + art2.precioIvaReducido() + "€");
			break;
		case 3:
			System.out.println(art3.getNombre() + " - Precio: " + art3.getPrecio() + "€" + " - IVA: " + art3.getIva_super() +"%"+ " - PVP: " + art3.precioIvaSuper() + "€");
			break;	
		default:
			System.out.println("Solo puedes escoger 3 opciones. Intenta de nuevo.");
			break;
		}
  }
}
