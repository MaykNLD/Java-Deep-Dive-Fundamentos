package paquete5;
public class Prueba_Precio {

	public static void main(String[] args) {
		Precio p;          
        p = new Precio();   
        p.pone(56.8);       
        System.out.println("Valor = " + p.da());
        Precio q = new Precio();  
        q.euros=75.6;            
        System.out.println("Valor = " + q.euros);
    }

}
