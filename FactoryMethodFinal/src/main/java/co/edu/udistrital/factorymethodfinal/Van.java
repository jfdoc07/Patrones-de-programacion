package co.edu.udistrital.factorymethodfinal;

public class Van extends Vehiculo {

    public Van(double costoDistancia, double distancia, double costoMinimo) {
        super(costoDistancia, distancia, costoMinimo);
    }

    @Override
    public String realizarViaje() {
        //Logica para realizar un viaje con una van...
        return "Realizando viaje con una van...";
    }
    
}
