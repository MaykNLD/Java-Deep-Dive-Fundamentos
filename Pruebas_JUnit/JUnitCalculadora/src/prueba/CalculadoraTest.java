package prueba;

import static org.junit.Assert.*;

import org.junit.Test;

import calcular.Calculadora;

public class CalculadoraTest {


	
	@Test
	public void testSuma() {
		Calculadora oper = new Calculadora(20,10);
		int resultado=oper.suma();
		assertEquals(30,resultado);
			
	}

	/*	@Test
	public void testResta() {
		fail("Not yet implemented");
	}*/
	
	@Test
	public void testResta() {
		Calculadora oper = new Calculadora(20,10);
		int resultado=oper.resta();
		assertEquals(10,resultado);
	}

/*	@Test
	public void testMultiplica() {
		fail("Not yet implemented");
	}*/

	@Test
	public void testMultiplica() {
		Calculadora oper = new Calculadora(20,10);
		int resultado=oper.multiplica();
		assertEquals(200,resultado);
	}


	
	/*@Test
	public void testDivide() {
		fail("Not yet implemented");
	}*/
	
	@Test
	public void testDivide() {
		Calculadora oper = new Calculadora(20,10);
		
		int resultado=oper.divide();
		assertEquals(2,resultado);
	}

	
	@Test
	public void testMultiplicafalloprovocado() {
		Calculadora oper = new Calculadora(20,10);
		int resultado=oper.multiplica();
		//assertEquals("FALLO provocado",100,resultado);
		assertEquals("FALLO provocado",200,resultado);
		//fail("FALLO provocado");
	}

	
	@Test
	public void testDivideerror() {
		Calculadora oper = new Calculadora(20,2);
		int resultado=oper.divide();
		assertEquals(10,resultado);
	}
	
	@Test
	public void mayor() {
		Calculadora oper = new Calculadora(20,0);
		boolean resultado=oper.mayor();
		assertTrue(resultado);
	}
	
	@Test
	public void mayor2() {
		Calculadora oper = new Calculadora(30,50);
		boolean resultado=oper.mayor();
		assertFalse(resultado);
	}
	
	@Test
	public void testDivide2() {
		Calculadora oper = new Calculadora(20,1);
		int resultado=oper.divide2();
		assertEquals(20,resultado);
	}
	
	@Test
	public void testDivide3() {
		Calculadora oper = new Calculadora(20,0);
		Integer resultado=oper.divide2();
		assertNull(resultado);
	}
	
	@Test
	public void testDivide4() {
		Calculadora oper = new Calculadora(20,10);
		Integer resultado=oper.divide2();
		assertNotNull(resultado);
	}
	
	
	@Test (expected=java.lang.ArithmeticException.class)
	public void testDivide5() {
		Calculadora oper = new Calculadora(20,10);
		Integer resultado=oper.dividir();
		assertNotNull(resultado);
	}
	
}
