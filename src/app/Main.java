package app;

import model.Cliente;
import model.Empleado;
import model.Identificacion;
import util.IdInvalidoException;


public class Main {

    
    public static void main(String[] args) {
    try{
        Identificacion id=new Identificacion("12");
        
        
        //creamos el empleado con todos sus parametros
        Empleado trabajador=new Empleado("guia", id, "ariel", "ramirez", 24);
       
        //creamos el cliente con todos sus parametros
        Cliente cliente=new Cliente(933462433, "santiago", "mario", "fernandez", 43);
        
        
        //imprimimos el toString e informacion()
        System.out.println("----informacion----");
        System.out.println(cliente.getOrigen());
        System.out.println(cliente);
        System.out.println(trabajador);

        
    }catch(IdInvalidoException e){
            System.out.println("Error " + e.getMessage());
    }
    }
    
}
