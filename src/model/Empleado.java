
package model;

/**
 * Esta clase representa a un trabajador de la
 * empresa de Llanquihue Tour
 * 
 */
public class Empleado extends Persona {
    private String cargo;
    private Identificacion id;
/**
 * 
 * @param cargo representa el rol del empleado en la empresa
 * @param id representa el numero identificador del empleado
 * @param nombre representa el nombre del empleado
 * @param apellido representa el apellido del empleado
 * @param edad representa la edad del empleado
 */
    
    public Empleado(String cargo, Identificacion id, String nombre, String apellido, int edad) {
        super(nombre, apellido, edad);
        this.cargo = cargo;
        this.id = id;
    }

    public Empleado() {
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Identificacion getId() {
        return id;
    }

    public void setId(Identificacion id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "\nnombre: " + getNombre() + "\napellido: " + getApellido() + "\nedad: " + getEdad() + "\ncargo: " + cargo + "\nid: " +id;
    }
}
