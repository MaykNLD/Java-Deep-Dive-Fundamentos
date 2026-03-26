package calcular;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class CalculadoraTest2 {

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	}

	@Before
	public void setUp() throws Exception {
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void testSuma() {
		//fail("Not yet implemented");
	}

	@Test
	public void testResta() {
		//fail("Not yet implemented");
	}

	@Test
	public void testMultiplica() {
		//fail("Not yet implemented");
	}

	@Test
	public void testDivide() {
		//fail("Not yet implemented");
	}

	public void testPotencia1() {
		Calculadora oper = new Calculadora(0,0);
		int resultado=oper.potencia();
		assertEquals(null,resultado);
	}
	
	@Test 
	public void testPotencia() {
		Calculadora oper = new Calculadora(20,0);
		int resultado=oper.potencia();
		assertEquals(1,resultado);
	}
}
