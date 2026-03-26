package proyectoPruebaJunit;

public class Calculadora {
private Integer a, b;
	
	public Calculadora (Integer a, Integer b)
	{
		this.a=a;
		this.b=b;
	}
	public Boolean mayor(){
		boolean mayorq=true;
		if (a>b||a==b)
			return mayorq;
		else
			return mayorq==false;
	}

	public Integer suma(){
			
		return a+b;
	}
	
	public Integer resta(){
		
		if (a<b)
		return b-a;
		else
			return a-b;
	}
	
	public Integer multiplica(){
		
		return a*b;
	}
	public Integer divide(){
		
		return a/b;
	
	}
	public Integer divide2(){
		if(b!=0)
			return a/b;
		else
		return null;
	
	}
	public Integer divide3(){
		if (b==0) 
			throw new ArithmeticException("División por 0");
		return a/b;
	
	}

	public static void main(String[] args) {

Calculadora oper = new Calculadora(20,10);
		
		
		Integer resultados= oper.suma();
		Integer resultador= oper.resta();
		Integer resultadom= oper.multiplica();
		Integer resultadod= oper.divide();
		System.out.println(resultados);
		System.out.println(resultadom);
		System.out.println(resultadod);
		System.out.println(resultador);
	}

}
