package co.edu.udistrital.bridgefinal;

public class Taxi implements Vehiculo {

    private double costoPorKm;

    public Taxi(double costoPorKm) {
        this.costoPorKm = costoPorKm;
    }

    @Override
    public double getCostoPorKm() {
        return costoPorKm;
    }

    @Override
    public String realizarViaje(String origen, String destino) {
        return "Desplazando en taxi de " + origen + " a " + destino;
    }
}
