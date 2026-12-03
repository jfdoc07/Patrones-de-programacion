package co.edu.udistrital.factorymethodfinal;

public class Moto extends Vehiculo {

    public Moto(double costoDistancia, double distancia, double costoMinimo) {
        super(costoDistancia, distancia, costoMinimo);
    }

    @Override
    public String realizarViaje() {
        //Logica para realizar un viaje con una moto
        return "Realizando viaje con una moto...";
    }

}
