package Ficheros;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class EjercicioCifradoTexto {
	
	public static void main(String[] args) {
		//Prueba completa
		Scanner teclado = new Scanner (System.in);
		String fichero = null;
		int clave = 0;
		int claveCifrado = 0;
		String palabras = null;
		
		do {
			System.out.print("Dame nombre de fichero: ");
			fichero = teclado.next();
			System.out.print("Dame clave: ");
			clave = teclado.nextInt();
			System.out.print("Dime el cifrado: ");
			palabras = teclado.next();
			if(clave != 3) {
				System.err.println("ERROR: Solo puede ser clave 3");
			} else {
				guardarCifrado(fichero, palabras, clave);
			} 
			
						
		} while (clave != 3);
		
		do {
			System.out.print("Dame clave para leer cifrado: ");
			claveCifrado = teclado.nextInt();
			
			if(claveCifrado != clave) {
				System.err.println("ERROR: clave de cifrado incorrecto.");
			} else {
				System.out.println(leerCifrado(fichero, claveCifrado));
			}

		} while (claveCifrado != clave);

//		Prueba rapida
//		guardarCifrado("ficherin.txt", "Lili", 3);
//		System.out.println(leerCifrado("ficherino.txt", 3));
		
	}
	/**
	 * Funcion que guarda el mensaje dado en un fichero de texto plano.
	 * El mensaje se guardara cifrado según la codificación del Cesar, usando la clave dada.
	 * 
	 * @see <a href="https://es.wikipedia.org/wiki/Cifrado_C%C3%A9sar">Cifrado del Cesar</a>
	 * 
	 * @param path String con la ruta del fichero que contendrá el mensaje difrado. Si no existe se creará. Si existe se sobreescribirá. 
	 * @param mensaje String con el mensaje para guardar cifrado.
	 * @param clave entero positivo, usado para crifrar el mensaje.
	 */
	public static void guardarCifrado(String path, String mensaje, int clave) {
		
		String pathFile = "."+File.separator+"res"+File.separator+path;
		BufferedWriter bf = null;
		FileWriter fw = null;
		
		try {
			fw = new FileWriter(pathFile);
			bf = new BufferedWriter(fw);
			bf.write(cifradoCesar(mensaje, clave)); 
			
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		} finally {
			if (bf != null) {//cierra BufferWrite
				try {
					bf.close();
				} catch (IOException e) {
					System.err.println("ERROR: No cierra, esta abierto.");
					e.printStackTrace();
				}
			}
			if (fw != null) {//cierra BufferWrite
				try {
					fw.close();
				} catch (IOException e) {
					System.err.println("ERROR: No cierra, esta abierto.");
					e.printStackTrace();
				}
			}
			
		}
		
	}
	

	/**
	 * Función que lee un fichero de texto plano cifrado.
	 * El mensaje se descifrará usando el algoritmo de codificación del Cesar,
	 * usando la clave proporcionada, que debe ser correcta.
	 * 
	 * @see <a href="https://es.wikipedia.org/wiki/Cifrado_C%C3%A9sar">Cifrado del Cesar</a>
	 * 
	 * @param path String con la ruta al fichero cifrado. Debe existir y tener permisos de lectura.
	 * @param clave entero positivo usado como clave para descrifrar el mensaje. Debe ser la clave que se utilizó para cifrar el mensaje, si no el mensaje devuelto no tendrá sentido.
	 * @return un String con el mensaje descifrado. 
	 */
	public static String leerCifrado(String path, int clave) {
		
		String pathFile = "."+File.separator+"res"+File.separator+path;
		
		FileReader fr = null;
		BufferedReader br = null;
			
		try  {
//			bw =  new BufferedReader(new FileReader(pathFile));
			fr = new FileReader(pathFile);
			br = new BufferedReader(fr);
			
			String palabra = null;
			while ((palabra = br.readLine()) != null) {
				descifradoCesar(palabra, clave);
			}
		
		}catch (Exception e) {
			// TODO: handle exception
		} finally {
			if(fr != null) {
				try {
					fr.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if(br != null) {
				try {
					br.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		
		return descifradoCesar(path, clave);		
	}


	//método para cifrar el texto
    @SuppressWarnings("unused")
	private static String cifradoCesar(String texto, int clave) {
        StringBuilder cifrado = new StringBuilder();
        clave = clave % 26;
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) >= 'a' && texto.charAt(i) <= 'z') {
                if ((texto.charAt(i) + clave) > 'z') {
                    cifrado.append((char) (texto.charAt(i) + clave - 26));
                } else {
                    cifrado.append((char) (texto.charAt(i) + clave));
                }
            } else if (texto.charAt(i) >= 'A' && texto.charAt(i) <= 'Z') {
                if ((texto.charAt(i) + clave) > 'Z') {
                    cifrado.append((char) (texto.charAt(i) + clave - 26));
                } else {
                    cifrado.append((char) (texto.charAt(i) + clave));
                }
            }
        }
        return cifrado.toString();
    }

    //método para descifrar el texto
    @SuppressWarnings("unused")
	private static String descifradoCesar(String texto, int clave) {
        StringBuilder cifrado = new StringBuilder();
        clave = clave % 26;
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) >= 'a' && texto.charAt(i) <= 'z') {
                if ((texto.charAt(i) - clave) < 'a') {
                    cifrado.append((char) (texto.charAt(i) - clave + 26));
                } else {
                    cifrado.append((char) (texto.charAt(i) - clave));
                }
            } else if (texto.charAt(i) >= 'A' && texto.charAt(i) <= 'Z') {
                if ((texto.charAt(i) - clave) < 'A') {
                    cifrado.append((char) (texto.charAt(i) - clave + 26));
                } else {
                    cifrado.append((char) (texto.charAt(i) - clave));
                }
            }
        }
        return cifrado.toString();
    }

	
}
