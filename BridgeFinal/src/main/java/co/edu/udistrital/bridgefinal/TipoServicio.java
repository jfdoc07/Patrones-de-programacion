package co.edu.udistrital.bridgefinal;

public abstract class TipoServicio {
    
    protected Vehiculo vehiculo;
    protected double recargoODescuento;

    public TipoServicio(Vehiculo vehiculo, double recargoODescuento) {
        this.vehiculo = vehiculo;
        this.recargoODescuento = recargoODescuento;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }
    
    public abstract DatosViaje solicitar(String origen, String destino, double km);
    
}
