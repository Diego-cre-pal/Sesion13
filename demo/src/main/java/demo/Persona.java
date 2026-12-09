package demo;

/**
 * Clase que representa a una persona con nombre y edad.
 * 
 * @author Diego
 */

public class Persona {
    private String nombre;
    private int edad;
    /**
     * 
     * @param nombre Nombre de la persona
     * @param edad Edad de la persona
     */

    public Persona() {
    }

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
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Persona{nombre='" + nombre + "', edad=" + edad + '}';
    }
}
