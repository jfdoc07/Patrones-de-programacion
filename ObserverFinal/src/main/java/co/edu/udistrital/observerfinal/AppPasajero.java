package co.edu.udistrital.observerfinal;

public class AppPasajero implements Observador {
    private final String nombre;
    private final int destino;

    public AppPasajero(String nombre, int destino) {
        this.nombre = nombre;
        this.destino = destino;
    }

    @Override
    public String actualizar(String codigoBus, int posicion, String nombreParada) {
        if (posicion == destino - 1) {
            return "[App " + nombre + "] Proxima parada es tu destino, preparate";
        } else if (posicion == destino) {
            return "[App " + nombre + "] Llegaste a " + nombreParada;
        }
        return "";
    }
}
