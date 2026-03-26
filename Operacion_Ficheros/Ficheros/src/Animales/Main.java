package Animales;

import java.util.Arrays;

public class Main {

	public static void main(String[] args) {
		
//		Mamiferos unaBallena = new Mamiferos(0);
//		System.out.println("Una ballena");
//		unaBallena.queComes();
//		System.out.println("tengo "+unaBallena.getPatas()+" patas");
		
		Perro unPerro = new Perro("Hasky");
//		System.out.println("Un perro");
//		unPerro.queComes();
//		System.out.println("tengo "+unPerro.getPatas()+" patas");
		
		Cabra unaCabra = new Cabra();
//		System.out.println("Una cabra");
//		unaCabra.queComes();
		
		Canguro unCanguro = new Canguro(false);
//		System.out.println("Una canguro");
//		unCanguro.queComes();
//		System.out.println("tengo "+unCanguro.getPatas()+" patas");

		Mamiferos[] zoo = {/*unaBallena,*/ unPerro, unaCabra, unCanguro};
		for(int i = 0; i < zoo.length; i++) {
			System.out.println("tengo "+ zoo[i].getPatas()+" patas");
			zoo[i].diAlgo();
		}
		
		
		System.out.println("-Perro-");
		Mascota miMascotaPerro = unPerro;
		miMascotaPerro.venAqui();
		unPerro.venAqui();
		unPerro.hasteElMuerto();
		unPerro.sentado();
		
		System.out.println("-Gato-"); 
		Gato unMishi = new Gato();
		Mascota miMascotaMishi = unMishi;
		miMascotaMishi.venAqui();
		unMishi.venAqui();
		unMishi.diAlgo();
		
		
		System.out.println("EJEMPLO DEL 25/04");
		//Ordena array de numeros CORRECTO
		int[] ejemploDeArray = {1,2,3,4,9,6,5};
		System.out.println(Arrays.toString(ejemploDeArray));
		Arrays.sort(ejemploDeArray);
		System.out.println(Arrays.toString(ejemploDeArray));

		//Ordena array de clases con objetos NO FUNCIONA
		System.out.println(Arrays.toString(zoo));// Sin orden
		Arrays.sort(zoo);
		System.out.println(Arrays.toString(zoo));//Con orden segun sus patas
		
		ComparadorPorAlimentacion miComparador = new ComparadorPorAlimentacion();
		Arrays.sort(zoo, miComparador);
		System.out.println(Arrays.toString(zoo));//Ordenado segun su alimentacion

		Arrays.sort(zoo, miComparador.reversed());
		System.out.println(Arrays.toString(zoo));//Ordenado segun su alimentacion del reves
	}

}
