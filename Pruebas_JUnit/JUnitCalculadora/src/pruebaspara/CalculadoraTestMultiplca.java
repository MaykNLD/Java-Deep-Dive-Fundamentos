package pruebaspara;


import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.Collection;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.*;

import calcular.Calculadora;

@RunWith(Parameterized.class)
public class CalculadoraTestMultiplca {
	
	private int num1;
	private int num2;
	private int resul;
	
	public CalculadoraTestMultiplca(int num1,int num2, int resul) {
		this.num1=num1;
		this.num2=num2;
		this.resul=resul;
						
	}
	
	@Parameters
	public static Collection<Object[]>numeros(){
		return Arrays.asList(new Object[][] {{20,10,200},{30,-2,-60},{5,2,10}});
	}
	
	@Test 
	public void testMultiplica() {
		Calculadora oper = new Calculadora(num1,num2);
		int resultado=oper.multiplica();
		assertEquals(resul,resultado);
	}

	
	
}
