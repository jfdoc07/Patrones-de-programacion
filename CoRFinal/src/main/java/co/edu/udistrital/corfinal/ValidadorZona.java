package co.edu.udistrital.corfinal;

import java.util.List;

public class ValidadorZona extends ManejadorSolicitud {

    private static final List<String> ZONAS = List.of("Bogotá", "Soacha", "Chía");

    @Override
    public String gestionarSolicitud(SolicitudViaje solicitud) {
        if (!ZONAS.contains(solicitud.zona())) {
            return "Rechazada: zona sin cobertura (" + solicitud.zona() + ")";
        }
        return gestionar(solicitud);
    }

}
