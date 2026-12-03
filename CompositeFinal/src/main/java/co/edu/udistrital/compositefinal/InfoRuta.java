package co.edu.udistrital.compositefinal;

import java.util.List;

public record InfoRuta(String nombre, double distanciaKm, double costo,
                       List<InfoRuta> detalle) {
}
