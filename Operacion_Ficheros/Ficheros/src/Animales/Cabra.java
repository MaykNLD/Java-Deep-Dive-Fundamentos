package Animales;

public class Cabra extends Mamiferos {

	private String pelaje = "corto";
	
	public Cabra() {
		super(4);
		this.setAlimentacio(TipoComida.HERVIBORO);
	}

	@Override
	public void diAlgo (){ 
//		super.diAlgo();
		System.out.println("Beee!");
	}
}
