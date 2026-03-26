package MainCubo;
import Cubo.*;
public class Cubo {

	public static void main(String[] args) {
		Cubo cubito = new Cubo();
		Cubo cubote = new Cubo();
		
		System.out.println("Cubito: \n");
		cubito.pinta();
		
		System.out.println("Cubote: ");
		cubote.pinta();
		
		System.out.println("Llena el cubito");
		cubito.llena();
		cubito.pinta();
		
		
	}

}
