import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Inmovall {

	public static void main(String[] args){
		
		lee_Fichero("C:\\Programacion\\provincias_1.txt");//PAD PROVINCIAS
		
	}
	
	public static void lee_Fichero(String el_name_del_fichero) {
		
		File f = new File (el_name_del_fichero); //LECTURA FICHERO
		if(!f.exists()) {
			System.out.println("Este fichero no existe: ("+el_name_del_fichero+")");
			
		} else {
			
			try {
				Scanner teclado = new Scanner(f);
				
				int contador_de_provincias = 0;
				
				float total1 =0;
				
				float min1 = Float.MAX_VALUE;
				float max1 = Float.MIN_VALUE;
				String min1Provincia="";
				String max1Provincia="";
				
				float total2 =0;
				float min2 = Float.MAX_VALUE;
				float max2 = Float.MIN_VALUE;
				String min2Provincia="";
				String max2Provincia="";
				
				float total3 =0;
				float min3 = Float.MAX_VALUE;
				float max3 = Float.MIN_VALUE;
				String min3Provincia="";
				String max3Provincia="";
				
				float total4 =0;
				float min4 = Float.MAX_VALUE;
				float max4 = Float.MIN_VALUE;
				String min4Provincia="";
				String max4Provincia="";
				
				while(teclado.hasNextLine()) {
					//LEE LINEA DE FICHERO PARA SACAR DATOS
					String linea_del_fichero = teclado.nextLine();
					contador_de_provincias++;
					
					String[] palabras = linea_del_fichero.split(" ");
					if(palabras.length != 5) {
						System.err.println("ERROR: fichero no localizado o no existe");
						return;
					} else {
						String provincia = palabras[0];
						//PRIMER TRIMESTRE
						float primero = Float.parseFloat(palabras[1]); 
						total1 = total1 + primero;
						if(primero> max1) {
							max1=primero;
							max1Provincia = provincia;
						}
						if(primero< min1) {
							min1=primero;
							min1Provincia = provincia;
						}
						
						//SEGUNDO TRIMESTRE
						float segundo = Float.parseFloat(palabras[2]);
						total2 = total2 + segundo;
						
						if(segundo> max2) {
							max2=segundo;
							max2Provincia = provincia;
						}
						if(segundo< min2) {
							min2=segundo;
							min2Provincia = provincia;
						}
			
						//TERCERO TRIMESTRE
						float tercero = Float.parseFloat(palabras[3]); 
						total3 = total3 + tercero;
						
						if(tercero> max3) {
							max3=tercero;
							max3Provincia = provincia;
						}
						if(tercero< min3) {
							min3=tercero;
							min3Provincia = provincia;
						}
						
						//CUARTO TRIMESTRE
						float cuarto = Float.parseFloat(palabras[4]); 
						total4 = total4 + cuarto;
						if(cuarto> max4) {
							max4=cuarto;
							max4Provincia = provincia;
						}
						if(cuarto< min4) {
							min4=cuarto;
							min4Provincia = provincia;
						}

					}
					
				}
				//MEDIA TOTAL DEL PRECIO DE LAS PROVINCIAS
				System.out.println("Media del precio: "+total1/contador_de_provincias+" €");
				
                //SACA VALOR MAS ALTO  Y BAJOS POR PROVINCIA
				System.out.println("Trimistre 1: "+"Más alto es "+max1Provincia+" "+max1+" €"+" - El más bajo es "+min1Provincia+" "+min1 +" €"+
						"\nTrimistre 2: "+"Más alto es "+max2Provincia+" "+max2+" €"+" - El más bajo es "+min2Provincia+" "+min2 +" €"+
						"\nTrimistre 3: "+"Más alto es "+max3Provincia+" "+max3+" €"+" - El más bajo es "+min3Provincia+" "+min3 +" €"+
						"\nTrimistre 4: "+"Más alto es "+max4Provincia+" "+max4+" €"+" - El más bajo es "+min4Provincia+" "+min4 +" €");
				
			} catch (IOException e) {
				System.err.println("ERROR: Archivo no se puede leer o no hay datos");
			}
		}
   }

}