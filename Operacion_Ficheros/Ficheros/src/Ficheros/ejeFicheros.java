package Ficheros;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class ejeFicheros {

	public static void main(String[] args) {
//		ficheroBasico();
//		ficheroBasico2();
//		ficheroBasicoYBuffer();
		ficheroBasicoYScanner();
//		ficheroBasicoEscritura();
//		ficheroEscrituraBinario();
//		ficheroLecturaBinario();
		
		//BUSCAR COMO USAR
//		File unFichero = new File(".\\res\\ficheroNuevo.txt");
//		System.out.println(unFichero.lastModified());//saber cuando se creo el file o fichero
//		Date dia = new Date(1648839124474 * 1000); 
//		System.out.println(dia);
		

	}
	public static void ficheroBasico() {
		String rutaTxt = ".\\res\\ejemplo.txt";
		FileReader miFileReadear = null;
		
		try {
			//intento abrir fichero
			miFileReadear = new FileReader(rutaTxt);
			
			//leer fichero
			System.out.println("Fichero leido correctamente.");
			int letraCodificada = miFileReadear.read();
						
			while(letraCodificada != -1) {
				System.out.print((char)letraCodificada);
				letraCodificada = miFileReadear.read();
			}
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			//Si quiero doy mensaje sino excepcion por defecto
		} catch (IOException e) {
			e.printStackTrace();
			//doy la excepcion a todo
		} finally {
			//cerrar fichero
			try {
				if(miFileReadear != null) {
					miFileReadear.close();
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	//MAL USO DEL BUFFER
	public static void ficheroBasico2() {
		String rutaTxt = ".\\res\\ejemplo.txt";
		FileReader miFileReadear = null;
		
		try {
			//intento abrir fichero
			miFileReadear = new FileReader(rutaTxt);
			
			//leer fichero
			System.out.println("Fichero leido correctamente.");
			char[] buffer = new char[4];
			while(miFileReadear.read(buffer) != -1) {
				System.out.print(buffer);
			}
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			//Si quiero doy mensaje sino excepcion por defecto
		} catch (IOException e) {
			e.printStackTrace();
			//doy la excepcion a todo
		} finally {
			//cerrar fichero
			try {
				if(miFileReadear != null) {
					miFileReadear.close();
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	public static void ficheroBasicoYBuffer() {
		String rutaTxt = ".\\res\\ejemplo.txt";
		File unFichero = new File(rutaTxt);
		FileReader miFileReadear = null;
		BufferedReader miBuffer = null;
		try {
			//intento abrir fichero
			if(unFichero.exists() && unFichero.canRead() && unFichero.isFile()) {
				miFileReadear = new FileReader(unFichero);
				miBuffer = new BufferedReader(miFileReadear);
				//leer fichero
				String lineaLeida = null;
				
				while((lineaLeida = miBuffer.readLine()) != null) {
					System.out.println(lineaLeida);
				}
			}
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			//Si quiero doy mensaje sino excepcion por defecto
		} catch (IOException e) {
			e.printStackTrace();
			//doy la excepcion a todo
		} finally {
			//cerrar fichero
			try {
				if(miFileReadear != null) {
					miFileReadear.close();
				}
				if(miBuffer != null) {
					miBuffer.close();
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	public static void ficheroBasicoYScanner() {
		
		String rutaTxt = ".\\res\\ejemplo.txt";
		//intento abrir el fichero		
		File unFichero = new File(rutaTxt);
	
//		unFichero.exists();//para saber si existe
		
//		if(unFichero.isDirectory()) {//si es un directorio o no (Si tiene mas ficheros)
//			File[] listaFichero = unFichero.listFiles();
//			//hacer for
//		}
	
		//miFileReader = new FileReader(rutaTxt);
		Scanner scannerFichero = null;
		try {
			scannerFichero = new Scanner(unFichero);
			while( scannerFichero.hasNext() ){
				System.out.print(scannerFichero.nextLine());
			}		
			
			scannerFichero.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			if(scannerFichero  != null) {
				scannerFichero.close();
			}
		}
		
		
	}
	
	public static void ficheroBasicoEscritura() {
		String path = "."+File.separator+"res"+File.separator+"ficheroNuevo.txt";
//		String path = ".\\res\\ficheroNuevo.txt";
		File fichero = new File(path);
		FileWriter fw = null;
		BufferedWriter bw = null;
		
		try {
			fw = new FileWriter(fichero);
			bw = new BufferedWriter(fw);
			
			bw.write("Hola Como estas");
			bw.write("Yo estoy bien");
			bw.newLine();
			bw.write("Que bien");
			
			System.out.println("Fichero creado..");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		} finally { //cerrar fichero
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
	
	public static void ficheroEscrituraBinario() {
		String rutaTxt = ".\\res\\ejemploEscrituraBinario.dat";

		File unFichero = new File(rutaTxt);
		FileOutputStream miFos = null;
		BufferedOutputStream miBuffer = null;
		ObjectOutputStream miOos = null;
		try {
			//comprobamos que el fichero existe y tiene permisos
			if(!unFichero.exists() || unFichero.canWrite()) {
				miFos = new FileOutputStream(unFichero);
				// meter en un buffer es opcional
				miBuffer = new BufferedOutputStream(miFos);
				//se podria haber hecho directo:
				//miOos = new ObjectOutputStream(miFos);
				miOos = new ObjectOutputStream(miBuffer);
				miOos.writeBoolean(true);
				miOos.writeInt(3);
				miOos.writeDouble(6.6);
				Integer[] arrayTest = {1,2,3,4,5};
				miOos.writeObject(arrayTest);
				JugadorBaloncesto j1 = new JugadorBaloncesto("50766098-S", "Mayk", Posicion.ALERO);
				miOos.writeObject(j1);
			}
			else {
				System.out.println("No se puede utilizar el fichero de salida");
			}		
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			//cerrar el fichero
			try {
				if(miOos != null) {
					miOos.close();
				}
				if(miBuffer != null) {
					miBuffer.close();
				}
				if(miFos != null) {
					miFos.close();
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	

	public static void ficheroLecturaBinario() {
		String rutaTxt = ".\\res\\ejemploEscrituraBinario.dat";

		File unFichero = new File(rutaTxt);
		FileInputStream miFis = null;
		BufferedInputStream miBuffer = null;
		ObjectInputStream miOis = null;
		try {
			//comprobamos que el fichero existe y tiene permisos
			if(!unFichero.exists() || unFichero.canWrite()) {
				miFis = new FileInputStream(unFichero);
				miBuffer = new BufferedInputStream(miFis);
				miOis = new ObjectInputStream(miBuffer);
				System.out.println(miOis.readBoolean());
				System.out.println(miOis.readInt());
				System.out.println(miOis.readLong());
				
				for(Integer i: (Integer[]) miOis.readObject()) {
					System.out.println(i);
				}
				
				Object algo = (JugadorBaloncesto)miOis.readObject();
				if(algo instanceof JugadorBaloncesto ) {
					JugadorBaloncesto jb= (JugadorBaloncesto) algo;
					System.out.println(jb);
				}
			}
			else {
				System.out.println("No se puede utilizar el fichero de salida");
			}		
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			//cerrar el fichero
			try {
				if(miOis != null) {
					miOis.close();
				}
				if(miBuffer != null) {
					miBuffer.close();
				}
				if(miFis != null) {
					miFis.close();
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
