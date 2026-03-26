package paquete4;
public class Main {

	public static void main(String[] args) {
		 Animal miAnimal = new Animal("SKY");
	        miAnimal.setEdad(6);
	        System.out.print("El nombre es: " + miAnimal.getNombre());
	        System.out.println(" y tiene " + miAnimal.getEdad() + " años");
	    }

}
