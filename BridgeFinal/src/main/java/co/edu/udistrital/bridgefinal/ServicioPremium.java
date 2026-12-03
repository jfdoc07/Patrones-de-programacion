package co.edu.udistrital.bridgefinal;

public class ServicioPremium extends TipoServicio {

    public ServicioPremium(Vehiculo vehiculo, double recargoODescuento) {
        super(vehiculo, recargoODescuento);
    }

    @Override
    public DatosViaje solicitar(String origen, String destino, double km) {
        double tarifa = vehiculo.getCostoPorKm() * km * recargoODescuento;
        String info = vehiculo.realizarViaje(origen, destino) + " en servicio premium";
        return new DatosViaje(origen, destino, tarifa, km, info);
    }

}
