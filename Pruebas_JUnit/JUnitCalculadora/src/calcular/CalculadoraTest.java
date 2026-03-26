package calcular;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class CalculadoraTest {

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
		Calculadora cal=new Calculadora(20,10);
		int resul=cal.suma();
		assertEquals (30,resul);
	}

	@Test
	public void testMultiplica() {
		Calculadora oper = new Calculadora(20,10);
		int resultado=oper.multiplica();
		assertEquals(200,resultado);
	}


	
	@Test
	public void testDivide() {
		Calculadora oper = new Calculadora(20,10);
		int resultado=oper.divide();
		assertEquals(2,resultado);
	}
	@Test
	public void testResta() {
		Calculadora oper = new Calculadora(20,10);
		int resultado=oper.resta();
		assertEquals(10,resultado);
	}


}
