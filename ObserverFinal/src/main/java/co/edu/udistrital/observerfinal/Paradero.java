package co.edu.udistrital.observerfinal;

public class Paradero implements Observador {
    private final String nombre;
    private final int miPosicion;

    public Paradero(String nombre, int miPosicion) {
        this.nombre = nombre;
        this.miPosicion = miPosicion;
    }

    @Override
    public String actualizar(String codigoBus, int posicion, String nombreParada) {
        int faltan = miPosicion - posicion;
        if (faltan > 0 && faltan <= 2) {
            return "[Paradero " + nombre + "] Bus " + codigoBus
                    + " llega en " + faltan + " parada(s)";
        } else if (faltan == 0) {
            return "[Paradero " + nombre + "] Bus " + codigoBus + " llego";
        }
        return "";
    }
}
