package ficheroEjeB;
import java.io.*;
import java.util.*;
	
public class ejeB2 {
	
	 public static void alumnos() {
		 String path = ".\\res\\alumnos_notas.txt";
		 File f = null;
//		 FileReader fr = null;
//		 BufferedReader br = null;
		 Scanner sc = null;
		 
		 List<String> notasAlumnos = new ArrayList<String>();
		 
		 int contador = 1;
	        try {
	            // Intentamos abrir el fichero
	            f = new File(path);
	            sc = new Scanner(f);
//	            br = new BufferedReader(fr);
	            
	            String[] valor = sc.nextLine().split("::");
	            
	            while(sc.hasNext()) {
		            int notas = 0;
//		            int media = 0;
	            	for(int i = 2; i < valor.length; i++) {
	            		notas += Integer.valueOf(valor[i]); 
	            		
	            	}
	            	
//	            	media = notas/double;
	            	
	            	notasAlumnos.add(String.format("\nNota: ", notas));
	            	
	            	contador++;
	            }
	            
	            for (String notas : valor) {
					System.out.println(notas);
				}
	            sc.close();
	       
	       } catch (IOException e) {
	           System.err.println("ERROR: El fichero no existe");
	       } catch (InputMismatchException e) {
	    	   System.err.println("ERROR: Caracter no deseado.");
	       } catch (NumberFormatException e) {
	            System.out.println("Error: " + e);
	       }
	   }

	 public static void alumnos2 () {
		 String path = ".\\res\\alumnos_notas.txt";
		 File f = new File(path);
		 FileReader fr = null;
		 BufferedReader br = null;
		 
		 String dato = null;
		 
		 List<String> nombresAlumnos = new ArrayList<String>();
		 List<String> notasAlumnos = new ArrayList<String>();
		 List<String> mediaAlumnos = new ArrayList<String>();
		 
		 if(f.exists() && f.isFile()) {
			 try {
				 
				 fr = new FileReader(f);
				 br = new BufferedReader(fr);
				 
				 while((dato = br.readLine()) != null) {
					 String[] alumnos = dato.split(":: ");
					 int valor = 0;
					 int sumaNotas = 0;
					 double media = 0;
					 
					 nombresAlumnos.add(alumnos[0]);
					 notasAlumnos.add(alumnos[1]);
					 
//					 for(int i = 0; i < alumnos.length; i++) {
						
						 for(int j = 2; j < notasAlumnos.size(); j++) {
//							 valor = Integer.valueOf(notasAlumnos.get(j));
//							 sumaNotas += valor; 
							 System.out.println(notasAlumnos.get(j));
//							 System.out.println(notasAlumnos.toString());
						 }
//					 }
					 
//					media = sumaNotas/notasAlumnos.size();
//					System.out.println("Media: "+media);
//		            mediaAlumnos.add(String.format("Media: ",media));
		            
		            for (String alumnosMedia : mediaAlumnos) {
//						 System.out.println(alumnosMedia);
					}
				 }
				 
				
				 
				 
			 } catch (IOException e) {
				 e.printStackTrace();
			 } finally {
				 if(br != null) {
					 try {
						br.close();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				 }
				 if(fr != null) {
					 try {
						fr.close();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				 }
			 }
		 }
	 }
}
