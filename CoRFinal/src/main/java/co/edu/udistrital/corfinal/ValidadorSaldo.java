package co.edu.udistrital.corfinal;

public class ValidadorSaldo extends ManejadorSolicitud{
    @Override
    public String gestionarSolicitud(SolicitudViaje solicitud) {
        if (solicitud.saldo() < solicitud.tarifa()) {
            return "Rechazada: saldo insuficiente";
        }
        return gestionar(solicitud);
    }
}
