package co.edu.udistrital.iteratorfinal;

import java.util.List;

public class IteradorTroncal extends IteradorFiltro {

    private final String troncal;

    public IteradorTroncal(List<Estacion> estaciones, String troncal) {
        super(estaciones);
        this.troncal = troncal;
    }

    @Override
    protected boolean cumple(Estacion e) {
        return e.troncal().equals(troncal);
    }

}
