package prueba;

import static org.junit.Assert.*;

import org.junit.Before;

import modelo.ArrayEnteros;

import org.junit.BeforeClass;
import org.junit.Test;

public class ArrayEnterosTest {
	
	private static Integer array[];
	
	@Before
	public void inicializar(){
		
		array=new Integer[4];
		array[0]=2;
		array[1]=1;
		array[2]=4;
		array[3]=3;		
	}

	@Test
	public void testSumaArray() {
		ArrayEnteros a = new ArrayEnteros(array);
		assertEquals(10, a.sumaArray());
	}
	
	@Test
	public void testMayorArray(){
		ArrayEnteros a = new ArrayEnteros(array);
		assertEquals(4, a.mayorArray());
	}
	
	@Test
	public void testPosicionArray(){
		ArrayEnteros a = new ArrayEnteros(array);
		assertEquals(2, a.posicionArray(4));
	}
	
	/*@Test(expected=java.util.NoSuchElementException.class)
	public void testPosicionArray2(){
		ArrayEnteros a = new ArrayEnteros(array);
		a.posicionArray(5);
	}
	
	@Test(expected=java.lang.IllegalArgumentException.class)
	public void testNull(){
		ArrayEnteros a = new ArrayEnteros(null);
	}*/
	
}
