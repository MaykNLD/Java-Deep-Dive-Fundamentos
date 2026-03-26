package MapasFrecuencias;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import Animales.*;


public class FrutasYVerdes {
	/*
	  CRUD   	List 	 			Set 				 Map
	 * C     	add()      			add()				put(k, v)   k=clave  v=valor
	 * R 		get(i)/next()   	next()				get(k)		k=clave
	 * U		set()				  X					put(k, v)	k=clave  v=valor
	 * D		remove()			remove()			remove()
	 * */
	public static void main(String[] args) {
		
		ejemploConjuntos();
//		ejemplosMapas();
	}

	public static void ejemplosMapas() {
		
		Map<String, Mamiferos> animalesMap = new TreeMap<>();
		
		Map<Integer, Character> tableroHLF = new HashMap<>();
		
		Map<String, Object> datosPersonas = new HashMap<>();
		
		Mamiferos unBoxer = new Perro("boxer");
		animalesMap.put("Canela", unBoxer);
		
		datosPersonas.put("nombre", "Michael");//put añade o sustituye
		System.out.println(datosPersonas);
		datosPersonas.put("edad", 21);
		System.out.println(datosPersonas);
		datosPersonas.put("edad", 22);
		System.out.println(datosPersonas);
//		datosPersonas.remove("edad");
//		System.out.println(datosPersonas);
		
		System.out.println(datosPersonas.get("nombre")); //mirar el valor con la clave
		
		datosPersonas.put("sobreNombre", "Mayk"); //añede una clave mas y un valor mas de ejemplo
		System.out.println(datosPersonas);
		
		System.out.println("Valores: "+datosPersonas.values());//devuelve los valores
		System.out.println("Claves: "+datosPersonas.keySet());//devuelve todas las claves
		
	}
	
	
	public static void ejemploConjuntos() {
		
		Set<String> frutas = new TreeSet<String>();//lo ordena alfabeticamente
		frutas.add("platano");//add añade dato
		frutas.add("fresas");
		frutas.add("melon");
		frutas.add("mango");
		frutas.add("kiwui");
		//"platano".equalsIgnoreCase("PlaTano");Ignora si hay mayusculas o no
		System.out.println(frutas);
		Set<String> verdes = new HashSet<String>();//entra en el orden dado
		verdes.add("melon");
		verdes.add("mango");
		verdes.add("judias");
		verdes.add("cesped");
		System.out.println(verdes);
		Set<String> todo = new TreeSet<String>();//union de todas las frutas
		todo.addAll(frutas);
		todo.addAll(verdes);
		System.out.println(todo);
		Set<String> frutasNoVerdes = new TreeSet<String>();//coge solo la interseccion del conjunto
		frutasNoVerdes.addAll(frutas);
		frutasNoVerdes.retainAll(verdes);
		System.out.println(frutasNoVerdes);
		
		System.out.println("_______________________");
		//retain de uno
		String busqueda = "mango";//con scanner tambien se puede buscar la palabra
		String mango = (frutas.contains(busqueda))? busqueda : null;
		System.out.println(mango);
		
//		for(int i = 0; i < frutas.size(); i++) {
//			System.out.println(frutas.forEach(null));
//		}
		System.out.println("_______________________");
		for(String fruta: frutas) {//for each 
			System.out.println(fruta);
		}
		System.out.println("_______________________");
		Iterator<String> miIterator = verdes.iterator();//funciona solo con collections
		while(miIterator.hasNext()) {
			String unaCosaVerde = miIterator.next();
			System.out.println(unaCosaVerde);
		}
		
		System.out.println("_______________________");
		//conjunto de un arbol
		Set<String> frutasTree = new TreeSet<String>();//lo ordena alfabeticamente
		frutasTree.add("platano");
		frutasTree.add("fresas");
		frutasTree.add("melon");
		frutasTree.add("mango");
		frutasTree.add("kiwui");
		System.out.println(frutasTree);
		//conjunto de hash
		Set<String> frutasHash = new HashSet<String>();//lo ordena un poco "aleatorio" una vez
		frutasHash.add("platano");
		frutasHash.add("fresas");
		frutasHash.add("melon");
		frutasHash.add("mango");
		frutasHash.add("kiwui");
		System.out.println(frutasHash);
		//conjunto Linked hash
		Set<String> frutasLinkeHash = new LinkedHashSet<String>();//lo ordena como se los coloca
		frutasLinkeHash.add("platano");
		frutasLinkeHash.add("fresas");
		frutasLinkeHash.add("melon");
		frutasLinkeHash.add("mango");
		frutasLinkeHash.add("kiwui");
		System.out.println(frutasLinkeHash);
		
		Set frutasOrdenado = new TreeSet<>(frutasLinkeHash);
		System.out.println(frutasOrdenado);
		
		System.out.println("_______________________");
		List<String> listaVerdes = new ArrayList<String>();//entra en el orden dado
		listaVerdes.add("melon");
		listaVerdes.add("mango");
		listaVerdes.add("judias");
		listaVerdes.add("cesped");
		listaVerdes.add("cesped");
		listaVerdes.add("cesped");
		listaVerdes.add("cesped");
		listaVerdes.add("cesped");
		System.out.println(listaVerdes);
		
		Set conjuntoVerdes = new TreeSet<>(listaVerdes);
		System.out.println(conjuntoVerdes);
		
		conjuntoVerdes = new LinkedHashSet<>(listaVerdes);
		System.out.println(conjuntoVerdes);
		
		String[] estaticoVerde = new String[conjuntoVerdes.size()];
		Iterator<String> iteratorConjuntoVerde = conjuntoVerdes.iterator();
		for(int i = 0; i < estaticoVerde.length; i++) {
			estaticoVerde[i] = iteratorConjuntoVerde.next();
		}
		for(int i = 0; i < estaticoVerde.length; i++) {
			System.out.println(estaticoVerde[i]);
		}
		
		List<String> otro = Arrays.asList(estaticoVerde); //transformar array normal a array list
		
		System.out.println("_______________________");
		System.out.println(esSubconjuntoPropio(frutasNoVerdes, frutas));
		System.out.println(esSubconjuntoPropio(frutas, frutasNoVerdes));
		System.out.println(esSubconjuntoPropio(frutas, frutas));
		
	}
	
	/*Habra 2 conjuntos del mismo tipo,  decir, si es un subconjunto propio
	funcion que devuelva un boolean si tiene un subconjunto
	si subconujto es subconjunto de principal, no son del mismo conjunto
	*/
	public static <T> boolean esSubconjuntoPropio (Set<T> principal, Set<T> candidato){
	
//		if(principal.containsAll(candidato)) {
//			return true;
//		}
//		return false;
//		return principal.containsAll(candidato)? true : false;
		return principal.containsAll(candidato) && !principal.equals(candidato);
	} 
}
