package paqueteArt;
public class Ejemplos {

	public static void main(String[] args) {
	
		Articulo articulo1 = new Articulo();
		Articulo articulo2 = new Articulo();
		
		
		articulo1.setCod("001");
		articulo1.titulo = "Titulo1";
		articulo1.formato = "DVD";
		articulo1.precio_alquiler = 2.50f;
		
		articulo2.setCod("002");
		articulo2.titulo = "Titulo2";
		articulo2.formato = "DVD";
		articulo2.precio_alquiler = 3f;
		
	
		System.out.println("Alquiler Art. " + articulo1.getCod() + ", 1 dia: " + articulo1.precio1());
		System.out.println("Alquiler Art. " + articulo1.getCod() + ", 2 dia: " + articulo1.precio2());
		System.out.println("Alquiler Art. " + articulo1.getCod() + ", 1 semana: " + articulo1.precio_semana());
		System.out.println("Alquiler Art. " + articulo2.getCod() + ", 1 dia: " + articulo2.precio1());
		System.out.println("Alquiler Art. " + articulo2.getCod() + ", 2 dia: " + articulo2.precio2());
		System.out.println("Alquiler Art. " + articulo2.getCod() + ", 1 semana: " + articulo2.precio_semana());
	}
}
