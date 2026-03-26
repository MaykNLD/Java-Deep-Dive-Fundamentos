package MainGato;
import GatoSimple.*;
public class Main {

	public static void main(String[] args) {
		GatoSimple garfield = new GatoSimple ("macho", "persa");
		
		System.out.println("hola gatito");
		garfield.maulla();
		System.out.println("toma tarta");
		garfield.come("tarta selva negra");
		System.out.println("toma pescado, a ver si esto te gusta");
		garfield.come("pescado");
		
		GatoSimple tom = new GatoSimple("macho", "bengala");
		
		System.out.println("Tom, toma sopita de verduras");
		tom.come("sopa de verduras");
		
		GatoSimple lisa = new GatoSimple("hembra", "Coon");
		
		System.out.println("gatitos, a ver como maulláis");
		garfield.maulla();
		tom.maulla();
		lisa.maulla();
		
		garfield.peleaCon(lisa);
		lisa.peleaCon(tom);
		tom.peleaCon(garfield);
		
		System.out.println(tom);
	}

}
//Preguntar si se puede en un solo String poner ambos gets
