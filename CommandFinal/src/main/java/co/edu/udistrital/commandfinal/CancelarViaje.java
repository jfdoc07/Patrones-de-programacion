package co.edu.udistrital.commandfinal;

public class CancelarViaje implements ComandoViaje{
    private final ServicioViaje servicio;
    private final String pasajero;
    private final String origen; 
    private final String destino;

    public CancelarViaje(ServicioViaje servicio, String pasajero, String origen, String destino) {
        this.servicio = servicio;
        this.pasajero = pasajero;
        this.origen = origen;
        this.destino = destino;
    }
    
    @Override
    public String ejecutar() {
        return servicio.cancelarViaje(pasajero);
    }

    @Override
    public String deshacer() {
        return servicio.crearViaje(pasajero, origen, destino);
    }
}
