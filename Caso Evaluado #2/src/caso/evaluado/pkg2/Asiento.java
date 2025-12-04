/*
 * Nombre Completo: Julian Francisco Quesada Víquez
 * Fecha de realización: 03/12/2025
 * Descripción: Clase Asiento
 */
package caso.evaluado.pkg2;

/**
 * Clase Asiento
 */
public class Asiento{
    
    // Atributos
    private String codigo;
    private String clase;
    private double precio;
    private String estado;
    private Pasajero pasajero;
    
    // Setters
    public void setCodigo(String codigo){
        this.codigo = codigo;
    }

    public void setClase(String clase){
        this.clase = clase;
    }

    public void setPrecio(double precio){
        this.precio = precio;
    }

    public void setEstado(String estado){
        this.estado = estado;
    }

    public void setPasajero(Pasajero pasajero){
        this.pasajero = pasajero;
    }
    
    // Getters
    public String getCodigo(){
        return codigo;
    }

    public String getClase(){
        return clase;
    }

    public double getPrecio(){
        return precio;
    }

    public String getEstado(){
        return estado;
    }

    public Pasajero getPasajero(){
        return pasajero;
    }
    
    /**
     * Constructor que llena los atributos con la información que se predeterminó
     * @param codigo
     * @param clase
     * @param precio
     * @param estado
     * @param pasajero 
     */
    public Asiento(String codigo, String clase, double precio){
        this.codigo = codigo;
        this.clase = clase;
        this.precio = precio;
        this.estado = "Libre";
        this.pasajero = null;
    }
    
    /**
     * Método para poder guardar el estado de "Ocupado" del asiento
     * en caso de que se reserve un asiento
     * @param pasajero 
     */
    public void ocupar(Pasajero pasajero){
        this.estado = "Ocupado";
        this.pasajero = pasajero;
    }
}
