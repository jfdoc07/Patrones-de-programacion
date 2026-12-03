package co.edu.udistrital.bridgefinal;

public class Van implements Vehiculo {

    private double costoPorKm;

    public Van(double costoPorKm) {
        this.costoPorKm = costoPorKm;
    }

    @Override
    public double getCostoPorKm() {
        return costoPorKm;
    }

    @Override
    public String realizarViaje(String origen, String destino) {
        return "Desplazando en van de " + origen + " a " + destino;
    }
}
