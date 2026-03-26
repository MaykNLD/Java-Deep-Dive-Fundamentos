package ListTrenLista;


public class Metro {
	//atributos
	private static int flota;
	private int id;
	private int linea;
	Vagones [] vagones;
	
	
	//constructor
	public Metro(int linea, int numeroVagones) {
		flota++;
		this.id = flota*1000;
		this.linea = linea;
		this.vagones = generarVagones(numeroVagones);
	}
	
	//get y set
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public int getLinea() {
		return linea;
	}
	
	public void setLinea(int linea) {
		this.linea = linea;
	}
	
	public static int getFlota () {
		return flota;
	}
	
	public static void setFlota(int flota) {
		Metro.flota = flota;
	}
	public Vagones[] getVagones () {
		return vagones;
	}
	
	public Vagones getUnVagon (int posicionVagon) {
	return getVagones()[posicionVagon-1];
}
	
	public boolean setUnVagon (int posicionVagon, Vagones nuevoVagon) {
		boolean comprobacion = false;
		if (posicionVagon <= vagones.length && posicionVagon > 0) {
			vagones[posicionVagon-1] = nuevoVagon;
			comprobacion = true;
		}else {
			comprobacion = false;
		}
		return comprobacion;
	}
	
	//metodos		
	private Vagones[] generarVagones(int numeroVagones) {
		Vagones [] vagones = new Vagones[numeroVagones];
		for (int i = 0; i < numeroVagones; i++) {
			vagones[i] = new Vagones(this.id);
		}
		return vagones;
	}

	public int aforoMaximo() {
		int aforoMaximo = 0;
		for (int i = 0; i < vagones.length; i++) {
			aforoMaximo = aforoMaximo + vagones[i].getAforoMaximo();
		}
		return aforoMaximo;
	}
	
	public int pasajerosActuales() {
		int pasajerosActuales = 0;
		for (int i = 0; i < vagones.length; i++) {
			pasajerosActuales = pasajerosActuales + vagones[i].getNumPasajeros();
		}
		return pasajerosActuales;
	}
	
	public boolean altaOcupacion() {
		return pasajerosActuales() > (aforoMaximo()*0.6);
	}
}
