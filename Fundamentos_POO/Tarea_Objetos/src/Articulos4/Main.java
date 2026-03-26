package Articulos4;

public class Main {

	public static void main(String[] args) {
		
		//Articulo con iva general
		Articulo articulo1 = new Articulo("Pijamas", 10, 21, 0, 0, 0);
		System.out.println(articulo1.getNombre() + " - Precio: " + articulo1.getPrecio() + "€" + " - IVA: " + articulo1.getIvaGeneral() +"%"+ " - PVP: " + articulo1.precioIvaGeneral() + "€");
		
		//Articulo con iva reducido
		Articulo articulo2 = new Articulo("Pasaje de avión",750.62, 0, 10, 0, 0);
		System.out.println(articulo2.getNombre() + " - Precio: " + articulo2.getPrecio() + "€" + " - IVA: " + articulo2.getIvaReducido() +"%"+ " - PVP: " + articulo2.precioIvaReducido() + "€");
		
		//Articulo con iva super reducido
		Articulo articulo3 = new Articulo("Libro de economia",25.6, 0, 0, 4, 0);
		System.out.println(articulo3.getNombre() + " - Precio: " + articulo3.getPrecio() + "€" + " - IVA: " + articulo3.getIvaSuper() +"%"+ " - PVP: " + articulo3.precioIvaSuper() + "€");
	}
}


//Nota: No olvidarse de hacer el Switch