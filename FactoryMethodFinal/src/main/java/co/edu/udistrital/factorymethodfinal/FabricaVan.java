package co.edu.udistrital.factorymethodfinal;

public class FabricaVan implements FabricaVehiculo {

    @Override
    public Vehiculo crearVehiculo(double costoDistancia, double distancia, double costoMinimo) {
        return new Van(costoDistancia, distancia, costoMinimo);
    }
    
}
