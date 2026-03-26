package pruebaParametrizada;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.Collection;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;

import modelo.ArrayEnteros;

@RunWith(Parameterized.class)
public class PruebaParametrizadaSuma {

		
		private Integer[] array=null;
		private Integer num;
		
		public PruebaParametrizadaSuma(Integer[] array, int num) {
			this.array=array;
			this.num=num;
			
							
		}
		
		@Parameters
		public static Collection<Object[]>numeros(){

			Integer[] a= {1,1,1,1};
			Integer[] b= {2,2,2,2};
			Integer[] c= {1,2,3,4,5,1,1};
			Integer[] d= {7,3};

			return (Collection<Object[]>) Arrays.asList(new Object[][] {{a ,4},{b ,8},{c ,17},{d ,10}});
		}
		
		@Test
		public void testSumaArray() {
			ArrayEnteros a = new ArrayEnteros(array);
			Integer resultado=a.sumaArray();
			assertEquals(num,resultado);
		}

		
		
	}

	

