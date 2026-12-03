package co.edu.udistrital.factorymethodfinal;

public class Carro extends Vehiculo {

    public Carro(double costoDistancia, double distancia, double costoMinimo) {
        super(costoDistancia, distancia, costoMinimo);
    }

    @Override
    public String realizarViaje() {
        //Logica adicional que se requiera para un carro...
        return "Realizando viaje con un carro...";
    }
}
