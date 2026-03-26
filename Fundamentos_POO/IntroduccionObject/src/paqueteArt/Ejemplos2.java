package paqueteArt;

public class Ejemplos2 {

	public static void main(String[] args) {
		Articulo articulo1 = new Articulo();
		Articulo articulo2 = new Articulo();
		
		
		articulo1.modificaValores("001", "Titulo", "DVD", 2.5f);
		articulo2.modificaValores("002", "Titulo2", "DVD", 3f);
		
		System.out.println("Alquiler Art. " + articulo1.getCod() + ", 1 dia: " + articulo1.precio1());
		System.out.println("Alquiler Art. " + articulo1.getCod() + ", 2 dia: " + articulo1.precio2());
		System.out.println("Alquiler Art. " + articulo1.getCod() + ", 1 semana: " + articulo1.precio_semana());
		System.out.println("Alquiler Art. " + articulo2.getCod() + ", 1 dia: " + articulo2.precio1());
		System.out.println("Alquiler Art. " + articulo2.getCod() + ", 2 dia: " + articulo2.precio2());
		System.out.println("Alquiler Art. " + articulo2.getCod() + ", 1 semana: " + articulo2.precio_semana());
	}

}
