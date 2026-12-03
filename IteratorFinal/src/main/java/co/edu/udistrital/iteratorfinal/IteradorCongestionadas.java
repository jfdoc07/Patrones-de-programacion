package co.edu.udistrital.iteratorfinal;

import java.util.List;

public class IteradorCongestionadas extends IteradorFiltro {

    private final int umbral;

    public IteradorCongestionadas(List<Estacion> estaciones, int umbral) {
        super(estaciones);
        this.umbral = umbral;
    }

    @Override
    protected boolean cumple(Estacion e) {
        return e.pasajeros() >= umbral;
    }

}
