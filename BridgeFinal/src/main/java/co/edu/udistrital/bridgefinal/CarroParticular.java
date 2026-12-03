package co.edu.udistrital.bridgefinal;

public class CarroParticular implements Vehiculo {

    private double costoPorKm;

    public CarroParticular(double costoPorKm) {
        this.costoPorKm = costoPorKm;
    }

    @Override
    public double getCostoPorKm() {
        return costoPorKm;
    }
    
    @Override
    public String realizarViaje(String origen, String destino) {
        return "Desplazando en carro de " + origen + " a " + destino;
    }
    
}
