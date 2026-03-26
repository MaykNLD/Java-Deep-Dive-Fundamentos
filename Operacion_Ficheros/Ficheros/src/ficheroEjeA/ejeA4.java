package ficheroEjeA;

import java.io.File;
import java.util.Scanner;

public class ejeA4 {

	public static void main(String[] args) {
		crearYMover();	
	}

	private static void crearYMover() {
		Scanner teclado = new Scanner(System.in);
		
		String texto = null;
		System.out.println("Dime nombre: ");
		texto = teclado.next();
		String path = "C:\\Documentos\\"+texto;
		
		File fichero = new File(path);
			
		System.out.println(fichero.mkdir());
		if(fichero.exists()) {
			System.out.println(fichero.getAbsoluteFile());
		}
	}

}
