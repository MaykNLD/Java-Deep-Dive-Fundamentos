package Persona_A2;

public class Persona {
	String nombre;
	String apellido;
	String dni;
    String edad;
	
    public Persona (String a, String b, String c, String d)
    {
        this.nombre = a;
        this.apellido = b;
        this.dni = c;
        this.edad = d;
    }

    public Persona ()
    { 
        this.nombre = ""; 
        this.apellido= "";
        this.dni = ""; 
        this.edad = "";
    }

    public String consultarNombre ()
    {
        return nombre;
    }

    public String consultarApellido ()
    {
        return apellido;
    }

    public String consultarDni ()
    {
        return dni;
    }

    public String consultarEdad ()
    {
        return edad;
    }
}

