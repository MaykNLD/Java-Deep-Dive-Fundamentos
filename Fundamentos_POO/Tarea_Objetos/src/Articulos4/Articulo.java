package Articulos4;

public class Articulo {
    private String nombre;
	private double precio;
	private int cuantosQuedan;
	private int iva_general;
	private int iva_reducido;
	private int iva_super;
	//METODOS
	public double precioIvaGeneral() {
		double precio_iva_general;
		precio_iva_general = getPrecio() * 1.21;
		return(precio_iva_general);
	}
	
	public double precioIvaReducido() {
		double precio_iva_reducido;
		precio_iva_reducido = getPrecio() * 1.10;
		return(precio_iva_reducido);
	}
	
	public double precioIvaSuper() {
		double precio_iva_super;
		precio_iva_super = getPrecio() * 1.04;
		return(precio_iva_super);
	}
	//Constructor clase
	 public Articulo(String nombre, double precio, int iva_general, int iva_reducido, int iva_super, int cuantosQuedan) {
		
		 //Acceso al objeto
		this.nombre = nombre;
		this.precio = precio;
		this.iva_general = iva_general;
		this.iva_reducido = iva_reducido;
		this.iva_super = iva_super;
		this.cuantosQuedan = cuantosQuedan;
	}
	 
	 //get y set nombre
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	//get y set precio
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(float precio) {
		this.precio = precio;
	}

	//get y set iva general
	public double getIvaGeneral() {
		return iva_general;
	}

	public void setIvaGeneral(int iva_general) {
		this.iva_general = iva_general;
	}

    //Get y Set iva reducido
	public double getIvaReducido() {
		return iva_reducido;
	}
	public void setIvaReducido(int iva_reducido) {
		this.iva_reducido = iva_reducido;
	}
	
	//Get y Set iva super reducido
	public double getIvaSuper() {
		return iva_super;
	}
	public void setIvaSuper(int iva_super) {
		this.iva_super = iva_super;
	}
	
	 
	//Get y Set cuantos quedan
	public int getCuantosQuedan() {
		return cuantosQuedan;
	}
	public void setCuantosQuedan(int cuantosQuedan) {
		this.cuantosQuedan = cuantosQuedan;
	}
}	
	
/* 1.21 - 1.10 - 1.04
 EJEMPLO
  double iva_reducido;
		iva_reducido = precio * 1.10;
		*/
