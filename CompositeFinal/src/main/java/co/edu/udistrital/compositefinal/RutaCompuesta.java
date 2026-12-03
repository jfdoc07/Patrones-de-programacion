package co.edu.udistrital.compositefinal;

import java.util.ArrayList;
import java.util.List;

public class RutaCompuesta implements ComponenteRuta {

    private final String nombre;
    private final List<ComponenteRuta> hijos = new ArrayList<>();

    public RutaCompuesta(String nombre) {
        this.nombre = nombre;
    }

    public void agregar(ComponenteRuta componente) {
        hijos.add(componente);
    }

    public void quitar(ComponenteRuta componente) {
        hijos.remove(componente);
    }

    @Override
    public InfoRuta obtenerInfo() {
        List<InfoRuta> detalle = new ArrayList<>();
        double distancia = 0; 
        double costo = 0;
        
        for(ComponenteRuta hijo : hijos){
            InfoRuta info = hijo.obtenerInfo();
            detalle.add(info);
            distancia += info.distanciaKm();
            costo += info.costo();
        }
        return new InfoRuta(nombre, distancia, costo, detalle);
    }
}
