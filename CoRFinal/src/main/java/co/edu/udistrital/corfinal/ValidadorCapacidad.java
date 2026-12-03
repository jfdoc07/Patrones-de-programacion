package co.edu.udistrital.corfinal;

public class ValidadorCapacidad extends ManejadorSolicitud {

    private int MAXIMO;

    public ValidadorCapacidad(int MAXIMO) {
        this.MAXIMO = MAXIMO;
    }

    @Override
    public String gestionarSolicitud(SolicitudViaje solicitud) {

        if (solicitud.numPasajeros() > MAXIMO) {
            return "Rechazada: máximo " + MAXIMO + " pasajeros por vehículo";
        }
        return gestionar(solicitud);
    }
}
