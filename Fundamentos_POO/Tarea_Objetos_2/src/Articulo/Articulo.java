package Articulo;

public class Articulo {
	//ATRIBUTOS
    private String nombre;
	private double precio;
	private int iva_general;
	private int iva_reducido;
	private int iva_super;
	private int cuantosQuedan;
	
	//METODOS OPERACIÓN IVA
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

	//CONSTRUCTOR PRINCIPAL
	 public Articulo(String nombre, double precio, int iva_general, int iva_reducido, int iva_super, int cuantosQuedan) {
		this.nombre = nombre;
		this.precio = precio;
		this.iva_general = iva_general;
		this.iva_reducido = iva_reducido;
		this.iva_super = iva_super;
		this.cuantosQuedan = cuantosQuedan;
	}

	//GET Y SET
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getCuantosQuedan() {
		return cuantosQuedan;
	}

	public void setCuantosQuedan(int cuantosQuedan) {
		this.cuantosQuedan = cuantosQuedan;
	}

	public int getIva_general() {
		return iva_general;
	}

	public void setIva_general(int iva_general) {
		this.iva_general = iva_general;
	}

	public int getIva_reducido() {
		return iva_reducido;
	}

	public void setIva_reducido(int iva_reducido) {
		this.iva_reducido = iva_reducido;
	}

	public int getIva_super() {
		return iva_super;
	}

	public void setIva_super(int iva_super) {
		this.iva_super = iva_super;
	}

 
}	
	

