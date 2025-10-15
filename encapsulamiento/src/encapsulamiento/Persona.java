package encapsulamiento;

public class Persona {
   
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        setEdad(edad); 
    }
  
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad >= 0) {
            this.edad = edad;
        } else {
            System.out.println("Edad no válida");
        }
    }

    public static void main(String[] args) {
        Persona p = new Persona("Arturo", 30);
        System.out.println(p.getNombre()); 
        System.out.println(p.getEdad());   

        p.setEdad(15); 
        p.setEdad(-5); 
        System.out.println(p.getEdad());  
        p.setNombre("Hortencia");
        System.out.println(p.getNombre());
    }
}



