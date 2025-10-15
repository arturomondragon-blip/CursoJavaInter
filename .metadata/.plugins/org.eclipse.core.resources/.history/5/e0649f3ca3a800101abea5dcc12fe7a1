package clases;

import herenciaInterface.Empleo;

public class Empleado extends Persona implements Empleo {

    // Atributo encapsulado
    private String lenguaje;

    // Constructor corregido
    public Empleado(String nombre, int edad, String lenguaje) {
        super(nombre, edad);  // Llama al constructor de Persona
        this.lenguaje = lenguaje;
    }

    // Getter y Setter para lenguaje
    public String getLenguaje() {
        return lenguaje;
    }

    public void setLenguaje(String lenguaje) {
        this.lenguaje = lenguaje;
    }

    // Implementación del método de la interfaz
    @Override
    public void programar() {
        System.out.println(getNombre() + " está programando en " + lenguaje + ".");
    }
}
