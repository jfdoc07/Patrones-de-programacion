package co.edu.udistrital.iteratorfinal;

public interface ColeccionesEstaciones {
    IteradorEstaciones crearIteradorNeuralgicas();
    IteradorEstaciones crearIteradorCongestionadas(int umbral);
    IteradorEstaciones crearIteradorTroncales(String troncal);
}
