package co.edu.udistrital.compositefinal;

import java.util.List;

public class Tramo implements ComponenteRuta{
    private final String medio;
    private final String origen;
    private final String destino;
    private final double distanciaKm;
    private final double costo;

    public Tramo(String medio, String origen, String destino, double distanciaKm, double costo) {
        this.medio = medio;
        this.origen = origen;
        this.destino = destino;
        this.distanciaKm = distanciaKm;
        this.costo = costo;
    }
    
    @Override
    public InfoRuta obtenerInfo() {
        return new InfoRuta(medio + ": " + origen + " -> " + destino,
                distanciaKm, costo, List.of());
    }
    
}
