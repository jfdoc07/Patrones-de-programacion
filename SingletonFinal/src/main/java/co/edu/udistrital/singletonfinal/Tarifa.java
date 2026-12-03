package co.edu.udistrital.singletonfinal;

public class Tarifa {

    private ModificadorTarifa modificador;
    private double tarifaBase;
    private double precioKm;
    private double distanciaKm;

    public Tarifa(double tarifaBase, double precioKm, double distanciaKm, ModificadorTarifa modificador) {
        this.tarifaBase = tarifaBase;
        this.precioKm = precioKm;
        this.distanciaKm = distanciaKm;
        this.modificador = modificador;
    }

    public double calcularTarifa() {
        return tarifaBase * precioKm * distanciaKm * modificador.getModificador();
    }

}
