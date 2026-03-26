package Ficheros;

import MisExcepciones.TestDeExcepcion;

public class excepciones {
	/**
	 * Yano revienta el programa
	 * @param divisor
	 * @return
	 */
	public static double ejemploInverso(double divisor) {
		return 1/divisor;
	}
	/**
	 * 
	 * @param cadena
	 * @return
	 * @throws NullPointerException ; si el parametro interno es nulo
	 * @throws ArrayIndexOutOfBoundsException
	 */
	
	/**
	 * Como me ha reventado que esto ya no devuelve excepciones...
	 */
	public static double ejemploInversoFraccion(double divisor){
		return 1/divisor;
	}
	
	/**
	 * ejemplo de funcion simple con excepciones
	 * @param cadena parametro de entrada
	 * @return la longitud del parametro de entrada
	 * @throws TestDeExcepcion uso de la excepcion creada por mi, que sustituye a la NullPointerException
	 */
	public static int longitudString(String cadena) throws TestDeExcepcion {
		try {
//			int[] array = new int[3];
//			System.out.println(array[5]);
			if(cadena == null) {
//				NullPointerException e = new NullPointerException("eh... me has pasado una cadena vacia, no se que hacer con esto"); 
//				throw e;
			}
			return cadena.length();
		}
		catch(ArrayIndexOutOfBoundsException excepcionCapturada1) {
			System.err.println("Error interno: no tiene nada que ver con la cadena");
			throw excepcionCapturada1;
		}
		catch(NullPointerException excepcionCapturada22) {
//			System.err.println("Me has pasado una cadena nula, que quieres que haga con esto???");
//			System.err.println(excepcionCapturada22.getMessage());
//
//			excepcionCapturada22.printStackTrace();
			TestDeExcepcion miExcepcion = new TestDeExcepcion();
			miExcepcion.setMensajeAdicional("Este es mi mensaje propio");
			miExcepcion.setNivelPreocupacion(5);
			throw miExcepcion;
		}
		finally {
			// utilizar este bloque para cosas que deben hacer si o si 
			// (ej: liberar recursos, cerrar ficheros y conexiones...)
			System.out.println("hola soy el finally");
		}
	}
	
}