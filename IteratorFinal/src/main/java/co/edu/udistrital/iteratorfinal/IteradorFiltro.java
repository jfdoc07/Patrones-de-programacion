package co.edu.udistrital.iteratorfinal;

import java.util.List;

public abstract class IteradorFiltro implements IteradorEstaciones {

    private final List<Estacion> estaciones;
    private int posicion = 0;
    
    protected IteradorFiltro(List<Estacion> estaciones) {
        this.estaciones = estaciones;
    }
    
    @Override
    public Estacion getSiguiente() {
        if(!hayMas()){
            throw new IllegalArgumentException("No hay mas estaciones");
        }
        return estaciones.get(posicion++);
    }

    @Override
    public boolean hayMas() {
        while (posicion < estaciones.size() && !cumple(estaciones.get(posicion))) {
            posicion++;
        }
        return estaciones.size() > posicion;
    }
    
    //El parametro que concretara cada iterador
    protected abstract boolean cumple(Estacion e);

}
