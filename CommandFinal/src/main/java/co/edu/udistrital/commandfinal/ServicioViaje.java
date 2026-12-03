package co.edu.udistrital.commandfinal;

public class ServicioViaje {

    public String crearViaje(String pasajero, String origen, String destino) {
        return "Creado viaje para " + pasajero + "\n" +
        "Origen: " + origen + "\n" + "Destino: " + destino;
    }
    
    public String cancelarViaje(String pasajero){
        return "Cancelar viaje para " + pasajero;
    }
}
