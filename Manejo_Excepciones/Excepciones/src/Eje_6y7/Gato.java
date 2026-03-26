package Eje_6y7;

public class Gato {
    
    //ATRIBUTOS
    private String nombre;
    private int edad;
    
    //CONSTRUCTOR
    public Gato(String nombre, int edad) throws Exception {
        this.nombre=nombre;
        this.edad=edad;       
    }
    
    //GETTERS Y SETTERS
    public String getNombre() {
        return this.nombre;
    }   
    public void setNombre(String nombre) throws Exception {
        if (nombre.length()<3) {
            throw new Exception("Hubo un error el nombre debe tener como minímo 3 letras");
        }       
        this.nombre = nombre;        
    }
    
    public int getEdad() {
        return this.edad;
    }  
    public void setEdad(int edad) throws Exception {
        if (edad<0) {
        	
            throw new Exception("Hubo un error la edad no puede ser negativa");
        }              
        this.edad = edad;        
    }
    
    //METODO
    public void imprimir() {
        System.out.println("El gato se llama "+this.getNombre()+" y su edad es "+this.getEdad());
    }
    
}