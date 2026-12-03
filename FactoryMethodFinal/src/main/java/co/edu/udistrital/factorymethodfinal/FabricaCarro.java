package co.edu.udistrital.factorymethodfinal;

public class FabricaCarro implements FabricaVehiculo {

    @Override
    public Vehiculo crearVehiculo(double costoDistancia, double distancia, double costoMinimo) {
        return new Carro(costoDistancia, distancia, costoMinimo);
    }
    
}
