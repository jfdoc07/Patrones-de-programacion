package co.edu.udistrital.corfinal;

public abstract class ManejadorSolicitud {
    private ManejadorSolicitud siguiente;

    public void setSiguiente(ManejadorSolicitud siguiente) {
        this.siguiente = siguiente;
    }
    
    public abstract String gestionarSolicitud(SolicitudViaje solicitud);
    
    public String gestionar(SolicitudViaje solicitud){
        if(siguiente != null){
            return siguiente.gestionarSolicitud(solicitud);
        }
        return "Solicitud aprobada a " + solicitud.pasajero();
    }
}
