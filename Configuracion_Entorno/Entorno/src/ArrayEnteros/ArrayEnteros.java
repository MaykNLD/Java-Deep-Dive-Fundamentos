package ArrayEnteros;

import java.util.NoSuchElementException;
/** ARRAY ENTEROS
 * @author NICOLAI LASCANO
 * @see MEDIANTE UN ARRAY TENDREMOS UNA EXCEPCIÓN QUE DARA COMO RESULTADO SU SUMA, SU ENTERO MAYOR Y SU POSICIÓN
 * @see <a href="http://www.manualweb.net/java/arrays-java/">Más información sobre arrays<a/>
 * @version version1
 * @since JDK1.1
 */
public class ArrayEnteros {
	/*DECLARACION CON METODO ARRAY*/
	private Integer array[];
	/** 
	 * @param a
	 * DA EL VALOR DE ENTEROS
	 * VA A DAR UNA EXCEPCIÓN EN EL CASO DE QUE SEA UN VALOR NULL DANDO UN CERO '0'
	 */
	public ArrayEnteros(Integer[] a) {
		if ((a==null) || (a.length==0))
			throw new IllegalArgumentException("No hay elementos");
		this.array = a;
	}
	/** 
	 * DECLARACION DE LA SUMA DEL ARRAY
	 * @param suma
	 * @return DA EL VALOR FINAL DE LA SUMA DE LOS ENTEROS INTRODUCCIDOS
	 */
	public int sumaArray(){
		int suma=0;
		
		for(Integer a:array)
			suma=suma+a;
		
		return suma;
	}
	/** 
	 * DEVUELVE EL NUMERO MAYOR DEL ARRAY
	 * @param max
	 * @return DEVUELVE EL NUMERO MAYOR
	 * @return EL NÚEMRO INTRODUCCIDO ES MENOR
	 */
	public int mayorArray(){
		int max=array[0];
		for (Integer a:array){
			if (a>max)
				max=a;
		}
		
		return max;
	}
	/** 
	 *@param n 
	 *DEVUELVE LA POSICIÑON DEL ARRAY EN n 
	 *@param n
	 * @return DA COMO RESULATDO LA POSICIÓN EN LA CADENA DEL ARRAY 
	 * @return SI NO ENCUENTRA LA POSICIÓN MUESTRA UNA EXCEPCIÓN
	 */
	public int posicionArray(int n){
		
		for (int i=0;i<array.length;i++){
			if(n==array[i])
				return i;
		}
		throw new NoSuchElementException("El elemento no se ha encontrado");
	}

}

