package Coche;

public class Coche {
	//ATRIBUTO DE CLASE
	private static int kilometrajeTotal = 0;
	
	//METODOS DE CLASE
	public static int getKilometrajeTotal() {
		return kilometrajeTotal;
	}
	
	private String marca;
	private String modelo;
	private int kilometraje;
	
	public Coche(String ma, String mo) {
		marca = ma;
		modelo = mo;
		kilometraje = 0;
	}

	public int getKilometraje() {
		return kilometraje;
	}
	
	//RECORREN UNA DETERMINADA DISTANCIA
	public void recorre(int km) {
		kilometraje += km;
		kilometrajeTotal += km;
	}
}
