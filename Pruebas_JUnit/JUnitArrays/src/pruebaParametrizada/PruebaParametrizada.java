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
public class PruebaParametrizada {

		
		private Integer[] array=null;
		private Integer num;
		int buscar;
		
		public PruebaParametrizada(Integer[] array, int buscar, int num) {
			this.array=array;
			this.num=num;
			this.buscar=buscar;
			
							
		}
		
		@Parameters
		public static Collection<Object[]>numeros(){

			Integer[] a= {1,7,8,4};
			Integer[] c= {1,2,3,4,5,1,1};
			Integer[] d= {7,3};

			return (Collection<Object[]>) Arrays.asList(new Object[][] {{a,8,2},{c,2,1},{d,7,0}});
		}
		
		@Test
		public void testMayor() {
			ArrayEnteros a = new ArrayEnteros(array);
			Integer resultado=a.posicionArray(buscar);
			assertEquals(num,resultado);
		}

		
		
	}

	

