package MisExcepciones;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ejerciciosExcepciones {
	
	public static void main(String[] args) throws Exception {
		
		Scanner teclado = new Scanner(System.in);
		//1
//		ejemploUno();		
		//2
//		ejemploDos();		
		//3
//		ejemploTres();
		//4
//		ejemploCuatro();
		//5
		int p = 0;
		int n = 0 ;
//		
		System.out.println("En numero n coloca (-1) para salir.");
		while(n != -1) {
			System.out.print("Dame numero(p): ");
			p = teclado.nextInt();
			ejemploCincoPositivo(p);
			System.out.print("Dame numero(n): ");
			n = teclado.nextInt();
			ejemploCincoNegativo(n);
		}
		
	}
	//1
	public static void ejemploUno() {
		Scanner teclado = new Scanner(System.in);
		
		int A = 0;
		
		System.out.print("Dame numero entero: ");
		
		try {
			//hacer aqui la funcion...
			A = teclado.nextInt();
			System.out.println(A);
		}catch (InputMismatchException  e) {
			System.err.println("ERROR: Valor introducido incorrecto, solo puede ser un numeros entero.");
		}
	}
	
	//2
	public static void ejemploDos() {
		Scanner teclado = new Scanner(System.in);
		
		int A = 0, B = 0;
		System.out.print("Dame numero entero(1): ");
		A = teclado.nextInt();
		System.out.print("Dame numero entero(2): ");
		B = teclado.nextInt();
		
		try {
			//hacer aqui la funcion...
			System.out.println(A/B);
		}catch (InputMismatchException  iMe) {
			System.err.println("ERROR: Valor introducido incorrecto.");
		}catch (ArithmeticException   aE) {
			System.err.println("ERROR: Valor introducido incorrecto.");
		}
	}
	
	//3
	public static void ejemploTres() {
		Scanner teclado = new Scanner(System.in);
		
		double[] miArray = new double[5];
		double numeros = 0;
		for (int i = 0; i < miArray.length; i++) {
			try {
		
				System.out.print(i+".Dame numero: ");
				numeros = miArray[i] = teclado.nextDouble();
				System.out.println(numeros+" ");

			}catch (InputMismatchException  iMe) {
				System.err.println("ERROR: Valor introducido incorrecto, no puede ser double.");
			}
		}
	}
	
	//4
	public static void ejemploCuatro() {
		Scanner teclado = new Scanner(System.in);
		int unoAlCien =  (int) (Math.random()*100+1);
		int unoAlDiez =  (int) (Math.random()*10+1);
		
		double [] miArray = new double [unoAlCien];
		
	}
	//5
	public static void ejemploCincoPositivo(int p) throws Exception {
				
		if(p >= 0) {
			System.out.println(p);
		} else {
			throw new Exception("ERROR: Solo puedes colocar numeros positivos enteros. No negativos como: "+p+".");
		}
		
	}
	
	public static void ejemploCincoNegativo(int n) throws Exception {
		
		if(n < 0) {
			System.out.println(n);
		} else {
			throw new Exception("ERROR: Solo puedes colocar numeros negativos enteros. No positivos como: "+n+".");
		}	
	}
}
