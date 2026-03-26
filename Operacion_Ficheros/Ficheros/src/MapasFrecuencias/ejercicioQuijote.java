package MapasFrecuencias;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class ejercicioQuijote {
	 static String fraseQuijote = "En un lugar de la Mancha, de cuyo nombre no quiero acordarme, no ha mucho tiempo que vivía un hidalgo de los de lanza en astillero, adarga antigua, rocín flaco y galgo corredor. Una olla de algo más vaca que carnero, salpicón las más noches, duelos y quebrantos los sábados, lantejas los viernes, algún palomino de añadidura los domingos, consumían las tres partes de su hacienda. El resto della concluían sayo de velarte, calzas de velludo para las fiestas, con sus pantuflos de lo mesmo, y los días de entresemana se honraba con su vellorí de lo más fino. Tenía en su casa una ama que pasaba de los cuarenta y una sobrina que no llegaba a los veinte, y un mozo de campo y plaza que así ensillaba el rocín como tomaba la podadera. Frisaba la edad de nuestro hidalgo con los cincuenta años. Era de complexión recia, seco de carnes, enjuto de rostro, gran madrugador y amigo de la caza. Quieren decir que tenía el sobrenombre de <Quijada>, o <Quesada>, que en esto hay alguna diferencia en los autores que deste caso escriben, aunque por conjeturas verisímiles se deja entender que se llamaba <Quijana>. Pero esto importa poco a nuestro cuento: basta que en la narración dél no se salga un punto de la verdad.";
	
	 /**
	  * Funcion que devuelve la frecuencia de cada palabra de la frase "frase"
	  * EJ:
	  * "La casa de la pradera"
	  * deberia de devolver: casa->1, de->1, la->2, pradera->1
	  * 
	  * @return Map donde hay que decidir la clave y el valor
	  */
	 public static void main(String[] args) {
//		 devolverFrecuencias();
		 System.out.println(devolverFrecuencias());

	  }
	 public static Map<String,Integer> devolverFrecuencias(){
			return devolverFrecuencias(fraseQuijote);
		}
	public static Map<String, Integer> devolverFrecuencias(String frase){

		String[] palabras = frase.toLowerCase().replaceAll(",","").replaceAll("/.", "").replaceAll(":","").replaceAll("<", "").replaceAll(">", "").split(" ");
//		System.out.println(Arrays.toString(palabras));
//		String fraseDelQuijote = "";
//
//		for(int i = 0; i < palabras.length; i++) {
//			palabras[i] = frase;
//			fraseDelQuijote = palabras[i];
//		}
		
		Map<String, Integer> respuesta = new TreeMap<>();

        for (String laFrase : palabras) {
			
        	Integer frecuencia = respuesta.get(laFrase);
        	
        	if(frecuencia == null) {
        		frecuencia = 1;
        	} else {
        		frecuencia++;
        	}
        	
        	respuesta.put(laFrase, frecuencia);
        	
		}
        	
		return respuesta;
	}
					
}
