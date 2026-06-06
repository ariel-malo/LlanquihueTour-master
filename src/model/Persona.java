
package model;

/**
 *Esta clase representa a un individuo natural
 *ya sea empleado o cliente.
 * @author ariel
 */
public class Persona {
    private String nombre;
    private String apellido;
    private int edad;

    public Persona() {
    }
/**
 * 
 * @param nombre representa el nombre de la persona
 * @param apellido representa el apellido de la persona
 * @param edad representa la edad de la persona
 */
    public Persona(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Persona{" + "nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + '}';
    }
    
}
