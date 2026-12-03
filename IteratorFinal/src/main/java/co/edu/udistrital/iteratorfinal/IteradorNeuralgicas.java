package co.edu.udistrital.iteratorfinal;

import java.util.List;

public class IteradorNeuralgicas extends IteradorFiltro {

    public IteradorNeuralgicas(List<Estacion> estaciones) {
        super(estaciones);
    }

    @Override
    protected boolean cumple(Estacion e) {
        return e.neuralgica();
    }
}
