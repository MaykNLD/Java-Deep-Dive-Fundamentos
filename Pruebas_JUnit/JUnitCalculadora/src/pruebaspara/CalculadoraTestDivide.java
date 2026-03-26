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
public class CalculadoraTestDivide {
	
	private int num1;
	private int num2;
	private int resul;
	
	public CalculadoraTestDivide(int num1,int num2, int resul) {
		this.num1=num1;
		this.num2=num2;
		this.resul=resul;
						
	}
	
	@Parameters
	public static Collection<Object[]>numeros(){
		return Arrays.asList(new Object[][] {{20,10,2},{6,2,3},{30,-2,-15}});
	}
	
	@Test 
	public void testDivide() {
		Calculadora oper = new Calculadora(num1,num2);
		int resultado=oper.divide();
		assertEquals(resul,resultado);
	}

	
	
}
