package Cubo;

public class Cubo {
	//ATRIBUTOS
	int capacidad;
	int contenido;
	//METODOS
	
	//CONSTRUCTOR
	public Cubo (int c){
		this.capacidad = c;
	}
	
	//GETTER
	public int getCapacidad() {
		return this.capacidad;
	}
	public int getContenido() {
		return this.contenido;
	}
	
	//SETTER
	public void setContenido(int litros) {
		this.contenido = litros;
	}
	
	//OTRO METODO
	public void vacia() {
		this.contenido = 0;
	}
	/*
	 LLENA CUBO AL MAXIMO DE SU CAPACIDAD
	 */
	public void llena() {
		this.contenido = this.capacidad;
	}
	/*
	PINTA EL CUBO EN LA PANTALLA
	SE MUESTRA LOS BOTONES DEL CUBO CON EL CARACTER # Y EL AGUA ～
	 */
	 void pinta() {
		for (int nivel = this.capacidad; nivel > 0; nivel--) {
			if (this.contenido >= nivel) {
				System.out.println("#～～～～#");
			}else {
				System.out.println("#    #");
			}
		}
		System.out.println("#####");
	}
	/*
	 * VUELCA EL CONTENIDO DE UN CUBO SOBRE OTRO
	 * ANTES DE ECHAR EL AGUA SE COMPRUEBA CUANTO LE CABE AL CUBO DESTINO
	 */
	
	public void vuelcaEn(Cubo destino) {
		int libres = destino.getCapacidad() - destino.getContenido();
		
		if (libres > 0) {
			if(this.contenido <= libres) {
				destino.setContenido(destino.getContenido() + this.contenido);
				this.vacia();
			}else {
				this.contenido -= libres;
				destino.llena();
			}	
		}
	}	
}


