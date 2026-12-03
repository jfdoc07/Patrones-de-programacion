package co.edu.udistrital.factorymethodfinal;

public abstract class Vehiculo {

    private double costoDistancia;
    private double distancia;
    private double costoMinimo;

    public Vehiculo(double costoDistancia, double distancia, double costoMinimo) {
        this.costoDistancia = costoDistancia;
        this.distancia = distancia;
        this.costoMinimo = costoMinimo;
    }

    public void setCostoDistancia(double costoDistancia) {
        this.costoDistancia = costoDistancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public void setCostoMinimo(double costoMinimo) {
        this.costoMinimo = costoMinimo;
    }
    
    public double calcularTarifa() {
        return costoMinimo + distancia * costoDistancia;
    }

    public abstract String realizarViaje();
}
