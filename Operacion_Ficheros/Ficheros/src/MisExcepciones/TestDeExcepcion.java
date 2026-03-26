package MisExcepciones;

public class TestDeExcepcion extends Exception {

	private String mensajeAdicional = "mensaje de excepcion por defecto";
	private int nivelPreocupacion = 1;
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	/**
	 * 
	 */
	public String getMensajeAdicional() {
		return mensajeAdicional;
	}

	public void setMensajeAdicional(String mensajeAdicional) {
		this.mensajeAdicional = mensajeAdicional;
	}

	public int getNivelPreocupacion() {
		return nivelPreocupacion;
	}

	public void setNivelPreocupacion(int nivelPreocupacion) {
		this.nivelPreocupacion = nivelPreocupacion;
	}

	
	@Override
	public String toString() {
		String mensaje ="";
		for(int i=0; i<nivelPreocupacion; ++i) {
			mensaje += mensajeAdicional + " " + super.toString()+'\n';
		}
		return mensaje;
	}
	
	

}
