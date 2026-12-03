package co.edu.udistrital.corfinal;

public class ValidadorDocumento extends ManejadorSolicitud {

    @Override
    public String gestionarSolicitud(SolicitudViaje solicitud) {
        if(solicitud.documento().isBlank()){
            return "Se requiere un documento";
        }
        return gestionar(solicitud);
    }
}
