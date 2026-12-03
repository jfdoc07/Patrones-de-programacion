package co.edu.udistrital.iteratorfinal;

import java.util.ArrayList;
import java.util.List;

public class SistemaTransMilenio implements ColeccionesEstaciones {
    private final List<Estacion> estaciones = new ArrayList<>();

    public void agregarEstacion(Estacion estacion) {
        estaciones.add(estacion);
    }

    @Override
    public IteradorEstaciones crearIteradorNeuralgicas() {
        return new IteradorNeuralgicas(estaciones);
    }

    @Override
    public IteradorEstaciones crearIteradorCongestionadas(int umbral) {
        return new IteradorCongestionadas(estaciones, umbral);
    }

    @Override
    public IteradorEstaciones crearIteradorTroncales(String troncal) {
        return new IteradorTroncal(estaciones, troncal);
    }
}
