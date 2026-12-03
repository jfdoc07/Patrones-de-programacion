package co.edu.udistrital.commandfinal;

public class SolicitarViaje implements ComandoViaje {

    private final ServicioViaje servicio;
    private final String pasajero;
    private final String origen; 
    private final String destino;

    public SolicitarViaje(ServicioViaje servicio, String pasajero, String origen, String destino) {
        this.servicio = servicio;
        this.pasajero = pasajero;
        this.origen = origen;
        this.destino = destino;
    }
    
    @Override
    public String ejecutar() {
        return servicio.crearViaje(pasajero, origen, destino);
    }

    @Override
    public String deshacer() {
        return servicio.cancelarViaje(pasajero);
    }
    
}
