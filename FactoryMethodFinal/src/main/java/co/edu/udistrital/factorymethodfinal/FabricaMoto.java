package co.edu.udistrital.factorymethodfinal;

public class FabricaMoto implements FabricaVehiculo {

    @Override
    public Vehiculo crearVehiculo(double costoDistancia, double distancia, double costoMinimo) {
        return new Moto(costoDistancia, distancia, costoMinimo);
    }
    
}
