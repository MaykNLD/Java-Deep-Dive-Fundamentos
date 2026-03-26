package paqueteArt;

public class Articulo {
	String cod;
	String titulo;
	String formato;
	float precio_alquiler;
	
	float precio1() {
		return (precio_alquiler);
	}
	
	float precio2() {
		float precio_total;
		
		precio_total = precio_alquiler * 1.80f;
		
		return (precio_total);
	}
	
	float precio_semana() {
		float precio_total;
		
		precio_total = precio_alquiler * 5;
		
		return (precio_total);
	}

	public void modificaValores(String cod_p, String titulo_p, String formato_p, float precio_p) {
		setCod(cod_p);
		titulo=titulo_p;
		formato=formato_p;
		precio_alquiler=precio_p;
	}
	
	public String getCod()
	{
		return cod;
	}
	
	public String getTitulo()
	{
		return titulo;
	}
	
	public String getFormato()
	{
		return formato;
	}
	
	public float getPrecio_alquiler()
	{
		return precio_alquiler;
	}

	public void setCod(String cod) {
		this.cod = cod;
	}
}	
	