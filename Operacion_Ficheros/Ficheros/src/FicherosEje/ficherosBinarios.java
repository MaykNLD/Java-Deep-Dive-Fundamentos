package FicherosEje;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class ficherosBinarios {

	 public static void main(String[] args) {
         
	       Persona p = new Persona("50766098s","Michael",20);
	       File f = new File(".\\res\\escritura.dat");
	        
	       escrbirBinario(f , p);
	       leerBinario(f);
	 }
	 
	 public static void escrbirBinario(File f, Persona p) {
		 try {
			 
			 if(!f.exists()) {
				 f.createNewFile();
			 }
	          FileOutputStream fos = new FileOutputStream(f);
	          ObjectOutputStream oos = new ObjectOutputStream(fos);
	          
	          oos.writeObject(p.toString());
	          
	          oos.close();
	             
	        } catch (IOException e) {
	            System.out.println("Error al escribir en el archivo. ");
	        }
	 }
	 
	 public static void leerBinario(File f) {
		try {
			FileInputStream fis = new FileInputStream(f);
			ObjectInputStream ois = new ObjectInputStream(fis);
			 
			System.out.println(ois.readObject());
			
			
			ois.close();
		} catch (Exception e) {
			e.addSuppressed(e);
			// TODO: handle exception
		}
	 }

}
