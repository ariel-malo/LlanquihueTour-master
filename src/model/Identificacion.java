
package model;

import util.IdInvalidoException;

/**
 *Esta clase representa el numero de identificacion
 *del empleado.
 * 
 */
public class Identificacion {
    private String numero;
/**
 * @param numero es el numero identificador del empleado
 */
    public Identificacion() {
    }

    public Identificacion(String numero) throws IdInvalidoException {
        //este if indica los digitos que acepta "[]" y los numeros que debe tener {10-99}
        if(!numero.matches("[0-9]{2}")){
            throw new IdInvalidoException("numero identificador incorrecto");
        }
        this.numero = numero;
    }

    public String getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return numero;
    }
    
}
