/*
 * Nombre Completo: Julian Francisco Quesada Víquez
 * Fecha de realización: 03/12/2025
 * Descripción: Clase Pasajero
 */
package caso.evaluado.pkg2;

/**
 * Clase Pasajero
 */
public class Pasajero{
    
    // Atributos
    private String nombre;
    private String pasaporte;
    private String nacionalidad;
    
    // Setters
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setPasaporte(String pasaporte){
        this.pasaporte = pasaporte;
    }

    public void setNacionalidad(String nacionalidad){
        this.nacionalidad = nacionalidad;
    }
    
    // Getters
    public String getNombre(){
        return nombre;
    }

    public String getPasaporte(){
        return pasaporte;
    }

    public String getNacionalidad(){
        return nacionalidad;
    }
    
    /**
     * Constructor que llena los atributos con la información que se predeterminó
     * @param nombre
     * @param pasaporte
     * @param nacionalidad 
     */
    public Pasajero(String nombre, String pasaporte, String nacionalidad){
        this.nombre = nombre;
        this.pasaporte = pasaporte;
        this.nacionalidad = nacionalidad;
    }
}
