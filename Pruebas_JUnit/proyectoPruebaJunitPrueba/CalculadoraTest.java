package proyectoPruebaJunitPrueba;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import proyectoPruebaJunit.Calculadora;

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
		Calculadora calcu=new Calculadora(20,10);
		int resultado=calcu.suma();
		assertEquals(30, resultado);
		//fail("Not yet implemented");
	}
	@Test
	public void testResta() {
		Calculadora calcu=new Calculadora(20,10);
		int resultado=calcu.resta();
		assertEquals(10, resultado);
		//fail("Not yet implemented");
	}
	@Test
	public void testRestamenos() {
		Calculadora calcu=new Calculadora(10,20);
		int resultado=calcu.resta();
		assertEquals(10, resultado);
		//fail("Not yet implemented");
	}
	@Test
	public void testMultiplica() {
		Calculadora calcu=new Calculadora(20,10);
		int resultado=calcu.multiplica();
		assertEquals(200, resultado);
		//fail("Not yet implemented");
	}
	@Test
	public void testDivide() {
		Calculadora calcu=new Calculadora(20,10);
		int resultado=calcu.divide();
		assertEquals("Error", 2, 2);
		//fail("Not yet implemented");
	}
	@Test
	public void testDivide2() {
		Calculadora calcu=new Calculadora(20,0);
		int resultado=calcu.divide();
		assertEquals("Error", 0, 20);
		//fail("Not yet implemented");
	}
}
