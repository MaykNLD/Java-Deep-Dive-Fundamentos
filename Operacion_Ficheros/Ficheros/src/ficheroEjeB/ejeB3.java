package ficheroEjeB;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ejeB3 {

	/**
	 * Implementa un programa que pida al usuario un nombre de archivo A para lectura y otro nombre de archivo B para escritura. 
	 * Leerá el contenido del archivo A (por ejemplo ‘usa_personas.txt’) y lo escribirá ordenado alfabéticamente en B 
	 * (por ejemplo ‘usa_personas_sorted.txt’).
	 */
	public static void ordenarArchivos(String A, String B) {
		
		String pathA = "."+File.separator+"res"+File.separator+"usa_nombres.txt";
		String pathB = "."+File.separator+"res"+File.separator+"usa_nombres2.txt";
		//archivos
		File f1 = new File(pathA);
		File f2 = new File(pathB);
		//lectura
		FileReader fr = null;
		BufferedReader br = null; 
		//escritura
		FileWriter fw = null;
		BufferedWriter bw = null;
		//lista de datos del fichero
		List <String> datosFichero = new ArrayList<String>();
		//valores a revisar antes
		boolean f1Comprueba = f1.exists() && f1.isFile();
		boolean f2Comprueba = f2.exists() && f2.isFile();
		
		try {

			if(!f2Comprueba){
				f2.createNewFile();
			}
			
			if(f1Comprueba && f2Comprueba) {
				//lectura
				fr = new FileReader(f1);
				br = new BufferedReader(fr);
				//escritura
				fw = new FileWriter(f2);
				bw = new BufferedWriter(fw);
				
				String lineaLeida = null;
				//recorre y guarda el archivo en una lista
				while((lineaLeida = br.readLine()) != null) {
					datosFichero.add(lineaLeida);
				}
				//ordena lista
				Collections.sort(datosFichero);
				
				//muestra lista ordena en otro fichero
				for (String datos : datosFichero) {
					bw.write(datos+"\n");
					System.out.print(datos+"\n");
				}
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if(br != null) {
				try {
					br.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if(fr != null) {
				try {
					fr.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if(bw != null) {
				try {
					bw.close();
				} catch (IOException e) {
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
		}	
		
	}
}
