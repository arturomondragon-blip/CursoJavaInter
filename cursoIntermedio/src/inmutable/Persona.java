package inmutable;
public class Persona {
	 private final String nombre;
	    private int edad;

	    public Persona(String nombre, int edad) {
	        this.nombre = nombre;
	        this.edad = edad;
	    }
	    public String getNombre() {
	        return nombre;
	    }

	    public int getEdad() {
	        return edad;
	    }
	    
	    public void setEdad(int edad) {
	    	this.edad = edad;
	    }
	  
	    public static void main(String[] args) {
	    	Persona p = new Persona("Ana", 25);
	    	System.out.println(p.getNombre());
	    	System.out.println(p.getEdad()); 
	    	p.setEdad(12);
	    	System.out.println(p.getEdad());
	    	
	    }
}
