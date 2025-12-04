/*
 * Nombre Completo: Julian Francisco Quesada Víquez
 * Fecha de realización: 03/12/2025
 * Descripción: Clase Main
 */
package caso.evaluado.pkg2;

// Librería de JOptionPane
import javax.swing.JOptionPane;

/**
 *  Clase Main
 */
public class CasoEvaluado2{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
        // Declaración de la matriz del avion (5 filas y 4 asientos)
        Asiento avion[][] = new Asiento[5][4];

        // Llamada del método "cargarAvion" para precargar los datos del avion
        cargarAvion(avion);

        // Declaración de la variable "opcion" para el menú
        int opcion = 0;

        do {
            // Creación del menu
            String menu = "Bienvenido al Sistema de Gestión de Reservas para Aerolineas!" + "\n\n"
                    + "1 - Ver Mapa del Avión" + "\n"
                    + "2 - Reservar Asiento" + "\n"
                    + "3 - Reservar Asiento (Cliente Frecuente)" + "\n"
                    + "4 - Consultar Pasajero por Asiento" + "\n"
                    + "5 - Ver Resumen del Vuelo" + "\n"
                    + "6 - Salir";

            // Solicitar al usuario que opción quiere ingresar
            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

            // Switch para manejar las opciones que quiera escoger el usuario1
            switch (opcion) {
                case 1:
                    verMapa(avion);
                    break;
                case 2:
                    reservarAsiento(avion, false);
                    break;
                case 3:
                    reservarAsiento(avion, true);
                    break;
                case 4:
                    consultarPasajero(avion);
                    break;
                case 5:
                    verResumenVuelo(avion);
                    break;
                case 6:
                    JOptionPane.showMessageDialog(null, "Muchas gracias por utilizar el sistema, hasta la próxima");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción ingresada no válida. Tiene que ser un valor entre 1-6");
            }
        } while (opcion != 6);
    }

    /**
     * Método para precargar los datos del avión
     *
     * @param avion
     */
    public static void cargarAvion(Asiento[][] avion){

        // Creación de un arreglo donde contenga las clases de los asientos
        String clases[] = {"Primera", "Business", "Economica"};

        // Creación de un arreglo donde contenga los precios de esas clases
        double precios[] = {500, 300, 100};

        // Creación de los ciclos for para declarar los datos de los asientos del avión
        for (int i = 0; i < avion.length; i++) {
            for (int j = 0; j < avion[0].length; j++) {

                // Declaración de la variable "codigo" para asignar el código que va a tener ese asiento
                String codigo = (i + 1) + "" + (char) ('A' + j);

                // Declaración de la variable "clase" sin inicializar para asignar que clase va a tener ese asiento
                String clase;

                // Declaración de la variable "precio" sin inicializar para asignar que precio va a tener ese asiento
                double precio;

                // Asingar clases y precios según en que fila se encuentra "0" = Primera, "1" = Business y "2" = Economica
                if (i == 0) {
                    clase = clases[0];
                    precio = precios[0];
                } else if (i == 1) {
                    clase = clases[1];
                    precio = precios[1];
                } else {
                    clase = clases[2];
                    precio = precios[2];
                }

                // Guardar la información de cada asiento en el avión
                avion[i][j] = new Asiento(codigo, clase, precio);
            }
        }
    }

    /**
     * Método que imprime la matriz con los detalles técnicos
     *
     * @param avion
     */
    public static void verMapa(Asiento[][] avion){

        // Declaración de la variable de "mensaje"
        String mensaje = "Mapa del Avión" + "\n\n";

        // Creación de los ciclos for para mostrar los asientos (las 5 filas y sus 4 asientos)
        for (int i = 0; i < avion.length; i++) {
            mensaje += "Fila " + (i + 1) + ": ";

            // Ciclo for donde se va a mostrar los asientos A.B.C.D
            for (int j = 0; j < avion[0].length; j++) {
                mensaje += avion[i][j].getCodigo() + " (" + avion[i][j].getEstado() + ") ";
            }

            mensaje += "\n";
        }

        // Mostrar el mapa del avión
        JOptionPane.showMessageDialog(null, mensaje);
    }
    
    /**
     * Método para poder reservar un asiento de los muchos que hay en el avión
     * @param avion
     * @param bandera 
     */
    public static void reservarAsiento(Asiento[][] avion, boolean descuento){
        
        // Creación de la variable fila para identificar que fila se quiere reservar
        int fila = Integer.parseInt(JOptionPane.showInputDialog("Hay 5 filas, entonces ingrese un valor entre 1-5")) - 1; // El -1 por el índice
        
        // Creación de la variable letra para identificar que letra quiere en esa fila para reservar
        String letra = JOptionPane.showInputDialog("Hay cuatro letras: A,B,C,D. Ingrese en la cual desea reservar").toUpperCase();
        
        // Declaración de la variable columna para guardar letra
        int columna = letra.charAt(0) - 'A';
        
        // Se crea ahora el objeto asiento
        Asiento asiento = avion[fila][columna];
        
        // Se hace una validación para verificar si ese asiento está ocupado
        if(!asiento.getEstado().equals("Libre")){
            JOptionPane.showMessageDialog(null, "El asiento en el que quieres reservar ya está ocupado");
            return;
        }
        
        // Ahora se declaran los datos del pasajero
        String nombre = JOptionPane.showInputDialog("Ingrese su nombre completo");
        String pasaporte = JOptionPane.showInputDialog("Ingrese la identificación de su pasaporte");
        String nacionalidad = JOptionPane.showInputDialog("Ingrese su nacionalidad");
        
        // Se crea el objeto del Pasajero con sus atributos
        Pasajero pasajero = new Pasajero(nombre,pasaporte,nacionalidad);
        
        // Se crea la variable del precio final
        double precioFinal = asiento.getPrecio();
        
        // Se hace una validación por si es un cliente frecuente
        if(descuento){
            
            // Si es de la clase "Economica" tiene un descuento de 10%
            if(asiento.getClase().equals("Economica")){
                precioFinal *= 0.90; // Esto es porque se paga el 90% del precio aplicando el 10% del descuento
            }
            // Si es de la clase "Business" tiene un descuento de 15%
            if(asiento.getClase().equals("Business")){
                precioFinal *= 0.85; // Esto es porque se paga el 85% del precio aplicando el 15% del descuento
            }
            // Si es de la clase "Primera" tiene un descuento de 18%
            if(asiento.getClase().equals("Primera")){
                precioFinal *= 0.82; // Esto es porque se paga el 82% del precio aplicando el 18% del descuento
            }
            
            JOptionPane.showMessageDialog(null, "Descuento aplicado con éxito! Precio final es de: " + precioFinal);
        }
        
        // Esto para marcar el asiento como ocupado
        asiento.ocupar(pasajero);
        
        JOptionPane.showMessageDialog(null, "Reservación completada!" + "\n\n" +
                                            "Nombre Completo: " + pasajero.getNombre() + "\n" +
                                            "Asiento: " + asiento.getCodigo() + "\n" + 
                                            "Clase: " + asiento.getClase() + "\n" +
                                            "Precio: $" + precioFinal);
    }
    
    /**
     * Método que brinda la información del pasajero que reservó ese asiento
     * @param avion 
     */
    public static void consultarPasajero(Asiento[][] avion){
        
        // Declaración de la variable fila para consultar sobre esa fila
        int fila = Integer.parseInt(JOptionPane.showInputDialog("Hay 5 filas, entonces ingrese un valor entre 1-5")) - 1; // El -1 por el índice
        
        // Declaración de la variable columna para consultar que letra sobre esa fila
        int columna = JOptionPane.showInputDialog("Hay cuatro letras: A,B,C,D. Ingrese en la cual desea reservar").toUpperCase().charAt(0) - 'A';
        
        // Creación del objeto de asiento para determinar cual asiento es el que queremos revisar
        Asiento asiento = avion[fila][columna];
        
        // Validación para revisar si ese asiento está ocupado por alguien
        if(!asiento.getEstado().equals("Ocupado")){
            JOptionPane.showMessageDialog(null,"El asiento que se quiere revisar no se encuentra ocupado");
            return;
        }
        
        // Se crea el objeto del pasajero consiguiendo los datos gracias al objeto asiento
        Pasajero pasajero = asiento.getPasajero();
        
        // Se imprime la información del pasajero
        JOptionPane.showMessageDialog(null, "Información personal del pasajero del asiento:" +  asiento.getCodigo() + "\n\n" +
                                            "Nombre Completo: " + pasajero.getNombre() + "\n" +
                                            "Pasaporte: " + pasajero.getPasaporte() + "\n" +
                                            "Nacionalidad: " + pasajero.getNacionalidad());
        
    }
    
    /**
     * Método que muestra la recaudación total y ocupación
     * @param avion 
     */
    public static void verResumenVuelo(Asiento[][] avion){
        
        // Declaración de las variables total, asientos libres y ocupados
        double total = 0;
        int asientosLibres = 0;
        int asientosOcupados = 0;
        
        // Creación de los ciclos for para recorrer todos los asientos del avion
        for(int i = 0; i < avion.length; i++){
            for(int j = 0; j < avion[0].length; j++){
                
                // Se hace una validación donde se obtiene el precio total de los asiento que se encuentren ocupados
                if(avion[i][j].getEstado().equals("Ocupado")){
                    total += avion[i][j].getPrecio();
                    asientosOcupados++;
                }else{
                    asientosLibres++;
                }
            }
        }
        
        // Declaración de la variable porcentaje de los asientos ocupados
        double porcentaje = (asientosOcupados * 100.0) / (asientosLibres + asientosOcupados);
        
        // Creación del mensaje final
        String mensaje = "Resumen del Vuelo" + "\n\n" +
                         "Total recaudado: $" + total + "\n" +
                         "Asientos libres: " + asientosLibres  + "\n" +
                         "Porcentaje de ocupación del avion: " + porcentaje + "%";
        
        // Se imprime el resultado del resumen del vuelo
        JOptionPane.showMessageDialog(null, mensaje);
    }
}
