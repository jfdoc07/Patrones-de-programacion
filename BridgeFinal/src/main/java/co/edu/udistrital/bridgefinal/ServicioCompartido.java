package co.edu.udistrital.bridgefinal;

public class ServicioCompartido extends TipoServicio {

    public ServicioCompartido(Vehiculo vehiculo, double recargoODescuento) {
        super(vehiculo, recargoODescuento);
    }

    @Override
    public DatosViaje solicitar(String origen, String destino, double km) {
        double tarifa = vehiculo.getCostoPorKm() * km * recargoODescuento;
        String info = vehiculo.realizarViaje(origen, destino) + " en servicio  compartido";
        return new DatosViaje(origen, destino, tarifa, km, info);
    }
    
}
