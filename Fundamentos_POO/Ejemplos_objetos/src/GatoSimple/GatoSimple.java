package GatoSimple;

public class GatoSimple {
	//ATRIBUTOS
	private String color, raza, sexo;
	private int edad;
	private float peso;
	
	//CONSTRUCTOR
	public GatoSimple(String sexo, String raza) {
		this.sexo = sexo;
		this.raza = raza;
	}
	//CONSTRUCTOR MAS COMPLETO
	/*public GatoSimple(String color, String raza,String sexo, int edad, float peso ) {
		this.color = color;
		this.raza = raza;
		this.sexo = sexo;
		this.edad = edad;
		this.peso = peso;
	}*/
	//GETTER
	public String getSexo() {
		return this.sexo;
	}
	public String getRaza() {
		return this.raza;
	}
	
	/*Hacer que maulla*/
	public void maulla() {
		System.out.println("Miauuuu");
	}
	
	/*Hacer que el gat ronronea*/
	public void ronronea() {
		System.out.println("mrrrrrr");
	}
	/**/
	public void come(String comida) {
		if (comida.equals("pescado")) {
			System.out.println("Hmmmm, gracias");
		}else {
			System.out.println("Lo siento, yo solo como pescado");
		}
	}
	/**/
	public void peleaCon(GatoSimple contrincante) {
		if (this.sexo.equals("hembra")) {
			System.out.println("no me gusta pelear");
		}else {
			if (contrincante.getSexo().equals("hembra")) {
				System.out.println("no peleo contra gatitas");
			} else {
				System.out.println("ven aquí que te vas a enterar");
			}
		}
	}
	//STRING
	public String toString() {	
		return "Su sexo es "+this.getSexo()+" y su raza es "+this.getSexo();
	}
}
