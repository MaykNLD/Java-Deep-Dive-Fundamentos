package ficheroEjeA;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ejeA5 {
	static String path = ".\\res\\ficherin.txt";
	public static void main(String[] args) {
		eliminarLineaFichero("asd");
		
	}
	
	
	
	public static void eliminarLineaFichero(String borrarLinea) {
		 
		
		
		File f = new File(path);
		File tempFile = new File(f.getAbsolutePath() + ".tmp");
		
		BufferedReader br = null;
		FileReader fr = null;
		
		FileWriter fw = null;
		PrintWriter pw  = null;
		
		
	    try {
	 
	        
	        if (!f.isFile()) {
	           f.createNewFile();
	        }
	 
	      
	        if(f.exists()) {
	        	fr = new FileReader(path);
		        br = new BufferedReader(fr);
		        
		        fw = new FileWriter(tempFile);
		        pw = new PrintWriter(fw);
		 
		        String linea = null;
		 
		        //Lee el fichero original
		        //Sobreescribe el fichero nuevo con el elemnto borrado
		        while ((linea = br.readLine()) != null) {
		 
		            if (!linea.trim().equals(borrarLinea)) {
		
		                pw.println(linea);
		                pw.flush();
		            }
		        }
	        }
	        
	        if(pw != null) {
	    		pw.close(); 
	    	}
	    	
	    	if(br != null) {
	    		try {
					br.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    	}
	        
	        
	        //Borra fichero original
	        if (!f.delete()) {
	            return;
	        }
	 
	        //Renombra el fichero nuevo como el original
	        if (!tempFile.renameTo(f)){
	 
	        }
	        
	    } catch (FileNotFoundException ex) {
	        ex.printStackTrace();
	    } catch (IOException ex) {
	        ex.printStackTrace();
	    } 
	    	  	
	    
	}
	

}
