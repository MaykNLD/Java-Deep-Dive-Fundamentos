package ficheroEjeA;

import java.io.File;
import java.util.Scanner;

public class ejeA3 {

	public static void main(String[] args) {
		cambiarNombre();
	}

	private static void cambiarNombre() {
		Scanner teclado = new Scanner(System.in);
		String destino = null;
		String origen = null;
		
		System.out.print("Dame ruta origen: ");
		origen = teclado.next();
		System.out.print("Dame ruta destino: ");
		destino = teclado.next();
		String pathOrigen =  "C:\\Documentos\\"+origen;
		String pathDestino =  "C:\\Documentos\\"+destino;
		
		File ficheroOrigen = new File(pathOrigen);
		File ficheroDestino = new File(pathDestino);
		
		if(ficheroOrigen.exists() && ficheroDestino.exists()) {
			ficheroOrigen.renameTo(ficheroDestino);
			System.out.println(ficheroDestino.getAbsolutePath());
		}
	}

}
