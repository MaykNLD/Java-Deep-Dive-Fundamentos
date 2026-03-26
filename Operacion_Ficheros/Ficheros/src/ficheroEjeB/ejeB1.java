package ficheroEjeB;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ejeB1 {
		
	/*Ejercicio B1 - Máximo y mínimo
	Implementa un programa que muestre por pantalla los valores máximos y mínimos del archivo ‘numeros.txt’.
	*/
	public static void maxYMin() {
		File doc = new File(".\\res\\numeros.txt");
		Scanner sc;
		int max = Integer.MAX_VALUE;
		int min = Integer.MIN_VALUE;
		int num = 0;
		try {
			sc = new Scanner(doc);
			while (sc.hasNextLine()) {
				
			num = sc.nextInt();//Saco cada numero del txt
			
			if (num < min) {
				min = num;
			} else {
			if (num > max) {
				max = num;

				}
			}

		}
		sc.close();
			if (num == 0) {
				System.err.println("No se ha podido leer ninguna nota");

			} else {
				System.out.println("Máximos: " + max + "Mínimo: " + min);
			}
		
			System.out.println(sc.nextLine());

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	} 

	public static void maxYMinList() {
		Scanner num= null;
		
		List<Integer> listaNumeros = new ArrayList<Integer>();
		
		//int max = Integer.MAX_VALUE;
		

		try {
			
			num = new Scanner(new File(".\\res\\numeros.txt")).useDelimiter(" ");// Revisar ruta en el paquete
			
			while (num.hasNext()) {

				int numero = num.nextInt();//Saco cada numero del txt

				listaNumeros.add(numero);//Agrego cada numero a la lista

			}
			
			Collections.sort(listaNumeros);//Ordeno la lista para sacar el maximo y el minimo (ordenado de menor a mayor)
			
			System.out.println("Minimo: " + listaNumeros.get(0));
			System.out.println("Maximo: " + listaNumeros.get(listaNumeros.size()-1));

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
}
