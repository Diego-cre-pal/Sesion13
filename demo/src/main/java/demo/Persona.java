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

    public static Persona fromString(String string){
        String[] parts = string.split(",");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Formato inválido. Se esperaba 'nombre,edad'");
        }
        try{
            String nombre = parts[0].trim();
            int edad = Integer.parseInt(parts[1].trim());
            return new Persona(nombre, edad);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Edad inválida. Se esperaba un número entero");
        }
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
