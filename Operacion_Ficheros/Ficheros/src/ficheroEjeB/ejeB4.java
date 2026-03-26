package ficheroEjeB;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class ejeB4 {

	/*
	 * Implementa un programa que genere aleatoriamente nombres de persona 
	 * (combinando nombres y apellidos de ‘usa_nombres.txt’ y ‘usa_apellidos.txt’). 
	 * Se le pedirá al usuario cuántos nombres de persona desea generar 
	 * y a qué archivo añadirlos (por ejemplo ‘usa_personas.txt’).*/
	
	//Como hacer un JList
	
	public static void nombresYApellido() {
		String pathN = "."+File.separator+"res"+File.separator+"usa_nombres.txt";
		String pathA = "."+File.separator+"res"+File.separator+"usa_apellidos.txt";
		String pathNombresYApellido = "."+File.separator+"res"+File.separator+"usa_personas.txt";
		
		File f1 = new File(pathN);
		File f2 = new File(pathA);
		File f3 = new File(pathNombresYApellido);
		
		Scanner scNombre = null;
		Scanner scApellido = null;
		
		FileWriter fw = null;
		BufferedWriter bw = null;
	
	
		List<String> nombres = new ArrayList<String>();
		List<String> apellidos = new ArrayList<String>();
		List<String> nombresApellidos = new ArrayList<String>();

		boolean f1Comprueba = f1.exists() && f1.isFile();
		boolean f2Comprueba = f2.exists() && f2.isFile();
				
		Random numAleatorio = new Random();
         
		try {
			if(!f3.exists()) {
				f3.createNewFile();
			}
			if(f1Comprueba && f2Comprueba) {
				//leer
				scNombre = new Scanner(f1);
				scApellido = new Scanner(f2);
				//escribir
				fw = new FileWriter(f3);
				bw = new BufferedWriter(fw);
				
				//Recorre ficheros
				while(scNombre.hasNext() && scApellido.hasNext()) {
					nombres.add(scNombre.nextLine());
					apellidos.add(scApellido.nextLine());

				}
				
				//Recorre los 5 nombres
				for (int i = 0; i < 5; i++) {
					//Almacena nombres en el arrayList
					nombresApellidos.add(nombres.get(numAleatorio.nextInt(nombres.size()))+" - "
					+apellidos.get(numAleatorio.nextInt(apellidos.size())));
				}
				
				//Escribe ArrayList
				for (String nomApe : nombresApellidos) {
					//Escribe en un fichero
					bw.write(nomApe);
					bw.newLine();
					
					System.out.println(nomApe);
				}
				
			}	
	
		} catch(IOException e) {
			e.printStackTrace();
		} finally {
			if(bw != null) {
				try {
					bw.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if(fw != null) {
				try {
					fw.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if(scNombre != null) {
				scNombre.close();
			}
			if(scApellido != null) {
				scApellido.close();
			}
		}
	}

}
