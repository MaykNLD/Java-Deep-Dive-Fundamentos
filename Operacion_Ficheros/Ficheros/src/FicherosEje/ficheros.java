package FicherosEje;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ficheros {
 
	public static void main(String[] args) {
		crearFicheroOCarpeta("Texto1.txt",true);
		listaFicherosYDocumentos("");
		escribirFichero("Texto1.txt","El Mayk");
		leerFichero("Texto1.txt");
		
	}
	private static void crearFicheroOCarpeta(String nombre, boolean ficheroOCarpeta) {
		String path = "C:"+File.separator+"Documentos"+File.separator+nombre;
		File f = new File(path);
		
		
		try {
			if(ficheroOCarpeta == true) {
				f.createNewFile();
			} else {
				f.mkdir();
			}
			
			
			
			System.out.println(f.getAbsolutePath());
		} catch (IOException e) {
			System.err.println("ERROR: No se creo carpeta o fichero.");
			e.printStackTrace();
		}
		
	}
	//---

	//---
	private static void listaFicherosYDocumentos(String nombre) {
		String path = "C:"+File.separator+"Documentos";
		File f = new File(path,nombre);
		if(f.isDirectory()) {
			if(f.exists()) {
				System.out.println(f.getAbsolutePath());
				File[] lista = f.listFiles();
				System.out.println("Lista:");
				for(int i = 0; i < lista.length; i++) {
					f = lista[i];
					if(f.isDirectory()) {
						System.out.println("[Dir]"+f.getName());
					} else if (f.isFile()) {
						System.out.println("[Fic]"+f.getName());
					}
				}
			} 
		} 
	}
	//---
	private static void escribirFichero(String nombre, String texto) {
		String path = "C:\\Documentos\\"+nombre;
		File f = new File(path);
		FileWriter fw = null;
		BufferedWriter bw = null;
		
		try {
			fw = new FileWriter(f);
			bw = new BufferedWriter(fw);
			
			bw.write("Autor: "+texto);
			bw.newLine();
			bw.write("Temgo amsiedad");
			
			System.out.println("Escritura hecha...");
		} catch (IOException e){
			e.printStackTrace();
		} finally {
			if (bw != null) {//cierra BufferWrite
				try {
					bw.close();
				} catch (IOException e) {
					System.err.println("ERROR: No cierra, esta abierto.");
					e.printStackTrace();
				}
			}
			
			if(fw != null) {//cierra FileWriter
				try {
					fw.close();
				} catch (IOException e) {
					System.err.println("ERROR: No cierra, esta abierto.");
					e.printStackTrace();
				}
			}
		}
	}
	//---
	public static void leerFichero(String nombre) {
		String path = "C:\\Documentos\\"+nombre;
		File f = new File(path);
		Scanner sc = null;
		
		
		try {
			sc = new Scanner(f);
			
			while (sc.hasNext()) {
				System.out.println(sc.nextLine());
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			
			
			if(sc != null) {
				sc.close();
			}
		}
		
	}	
}
