package Test;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import Integer.ArrayEnteros;

public class ArrayEnterosTest {

	
	 public static Integer array [];
	    
	 @BeforeClass
	    public static void inicializar(){
	        array = new Integer[4];
	        array[0]=2;
	        array[1]=1;
	        array[2]=4;
	        array[3]=3;
	        }
	     
	        @Test
	        public void testSumaArray() {
	            ArrayEnteros a = new ArrayEnteros (array);
	            assertEquals(10, a.sumaArray());
	        }
	        
	        @Test
	        public void testmultiplicarArray() {
	            ArrayEnteros a = new ArrayEnteros (array);
	            assertEquals(24, a.multiplicarArray());
	        }

	        @Test
	        public void testMayorArray() {
	            ArrayEnteros a = new ArrayEnteros (array);
	            assertEquals(4, a.mayorArray());
	        }
	        
	        @Test
	        public void testPosicionArray() {
	            ArrayEnteros a = new ArrayEnteros(array);
	            assertEquals(1, a.posicionArray(1));
	        }
	        
	        /*@Test (expected = java.lang.IllegalArgumentException.class)
	        public void testNull () 
	        {
	            ArrayEnteros a = new ArrayEnteros(null);
	        }
	        
	        @Test(expected = java.lang.IllegalArgumentException.class)
	        public void testPosicionArray2()
	        {
	            ArrayEnteros a = new ArrayEnteros(array);
	            a.posicionArray(5);
	        }*/
}
