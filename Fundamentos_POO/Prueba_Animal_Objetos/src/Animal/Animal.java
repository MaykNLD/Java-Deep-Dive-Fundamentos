package Animal;

public abstract class Animal {
	private Sexo sexo;
	
	public Animal(){
		sexo = Sexo.MACHO;
	}
	
	public Animal(Sexo s) {
		sexo = s;
	}
	
	public Sexo getSexo() {
		return sexo;
	}
	
	
	public String toString() {
		return "Sexo: " + this.sexo + "\n";
	}
	
	//HACE QUE EL ANIMAL DUERMA
	public void duerme() {
		System.out.println("Zzzzzzz");
	}
	
	/*
	 EL -ENUM- SOLO PODRA TENER UNO DE LOS POSIBLES VALORES 
	 */
	public enum Sexo{
		MACHO, HEMBRA, HERMAFRODITA
	}

	public void come(String comida) {
	}
}
