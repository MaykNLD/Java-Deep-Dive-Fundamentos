package ficheroEjeA;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ejeA1 {
/*Implementa un programa que pida al usuario introducir por teclado una 
 ruta del sistema de archivos (por ejemplo, “C:/Windows” o “Documentos”) 
 y muestre información sobre dicha ruta (ver función más abajo). 
 El proceso se repetirá una y otra vez hasta que el usuario introduzca una
  ruta vacía (tecla intro). Deberá manejar las posibles excepciones.
Necesitarás crear la función void muestraInfoRuta(File ruta) que dada una 
ruta de tipo File haga lo siguiente:
	Si es un archivo, mostrará por pantalla el nombre del archivo.
	Si es un directorio, mostrará por pantalla la lista de directorios y
 archivos que contiene (sus nombres). Deberá mostrar primero los directorios 
 y luego los archivos.
	En cualquier caso, añade delante del nombre la etiqueta [*] o [A] 
para indicar si es un directorio o un archivo respectivamente.
	Si el path no existe lanzará un FileNotFoundException.
*/
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			Scanner teclado = new Scanner(System.in);
			String texto = null;
			System.out.print("Dame ruta: ");
			texto = teclado.next();
			String path =  "C:\\Documentos\\"+texto;
			File fichero = new File(path);
			muestraInfoRuta(fichero);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void muestraInfoRuta(File ruta) throws FileNotFoundException {
		if(ruta.exists()) {
			if(ruta.isFile()) {
				System.out.println("[A]"+ruta.getName());
			} else {
				File[] lista = ruta.listFiles();
				for(int i = 0; i < lista.length; i++) {
					ruta = lista[i];
					if(ruta.isDirectory()) {
						System.out.println("[*]"+ruta.getName());
					} else {
						System.out.println("[A]"+ruta.getName());
					}
				}
			}
		}
	}
}
