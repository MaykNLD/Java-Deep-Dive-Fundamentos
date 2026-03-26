package Integer;

import java.util.NoSuchElementException;

public class ArrayEnteros {
	
	private Integer array[];

	public ArrayEnteros(Integer[] a) {
		if ((a==null) || (a.length==0))
			throw new IllegalArgumentException("No hay elementos");
		this.array = a;
	}
	
	public int sumaArray(){
		int suma=0;
		
		for(Integer a:array)
			suma=suma+a;
		
		return suma;
	}
	
	public int multiplicarArray(){
		int multiplicar=1;
		
		for(Integer a:array)
			multiplicar=multiplicar*a;
		
		return multiplicar;
	}
	
	public int mayorArray(){
		int max=array[0];
		for (Integer a:array){
			if (a>max)
				max=a;
		}
		
		return max;
	}
	
	public int posicionArray(int n){
		
		for (int i=0;i<array.length;i++){
			if(n==array[i])
				return i;
		}
		throw new NoSuchElementException("El elemento no se ha encontrado");
	}

}
