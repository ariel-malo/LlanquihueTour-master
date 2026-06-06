
package model;

/**
 * Esta clase representa a un cliente de la empresa de
 * Llanquihue Tour
 * @author ariel uwu
 */
public class Cliente extends Persona {
    private int telefono;
    private String origen;

    public Cliente() {
    }
    /**
     * @param telefono es el telefono del cliente
     * @param origen es de donde viene el cliente
     * @param nombre es el nombre del cliente
     * @param apellido es el apellido del cliente
     * @param edad es la edad del cliente
     */
    public Cliente(int telefono, String origen, String nombre, String apellido, int edad) {
        super(nombre, apellido, edad);
        this.telefono = telefono;
        this.origen = origen;
        
    }

    @Override
    public String toString() {
        return "nombre: " + getNombre() + "\napellido: " + getApellido() + "\nedad: " + getEdad() + "\ntelefono: " + telefono + "\norigen: " + origen;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

   
    
}
