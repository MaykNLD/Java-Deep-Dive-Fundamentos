package pruebaafterbefore;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

import calcular.Calculadora;

public class CalculadoraTest2 {

	
	private Calculadora oper;
	
	@Before
	public void CrearCalculadora(){
		oper=new Calculadora(20,10);	
	}
	
	@After
	public void BorrarCalculadora(){
		oper=null;	
	}

	
	@Test
	public void testSuma() {
		int resultado=oper.suma();
		assertEquals(30,resultado);
			
	}
		
	@Test
	public void testResta() {
		
		int resultado=oper.resta();
		assertEquals(10,resultado);
	}

	@Test
	public void testMultiplica() {
		int resultado=oper.multiplica(20,10);
		assertEquals(200,resultado);
	}
	
	@Test
	public void testDivide() {
		int resultado=oper.divide();
		assertEquals(2,resultado);
	}
	
	public void testPotencia1() {
		Calculadora oper = new Calculadora(0,0);
		int resultado=oper.potencia();
		assertEquals(null,resultado);
	}
	
	@Test 
	public void testPotencia() {
		Calculadora oper = new Calculadora(2,2);
		int resultado=oper.potencia();
		assertEquals(4,resultado);
	}

}
