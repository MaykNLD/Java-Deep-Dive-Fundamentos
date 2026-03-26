package Eje_6y7;

public class PruebaGato_6{
    
	public static void main(String[] args) {
    
       try { 
           Gato mishu = new Gato("Florindo", 9);
        
           mishu.imprimir();
        
           //EXCEPCIÓN MENOR A 3 LETRAS
           //mishu.setNombre("El");
        
           //EXCEPCIÓN  EDAD NEGATIVA
           //mishu.setEdad(-1);        
       }
        catch(Exception elmishi) {
          System.err.println(elmishi);            
       }
    
        System.out.println("Fin del programa");            
    }    
}