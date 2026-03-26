package paquete2;

public class Carro {
	
	String carroA;
	String carroM;
	public Carro() 
	{
		carroA = "Tesla";
		carroM = "Ford";
	} 
	
	public Carro (String carroA, String carroM)
	{
		this.carroA=carroA;
		this.carroM=carroM;
	}
	
	public String conducidoA()
	{
		return carroA;
	}
	
	public String conducidoM()
	{
		return carroM;
	}
	
	public void conducirA()
    {
		System.out.println("Haz conducido el carro automatico");
    }
	
	public void conducirM()
	{
		System.out.println("Haz conducido el carro en manual");
	}
}
