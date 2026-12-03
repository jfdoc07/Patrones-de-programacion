package co.edu.udistrital.observerfinal;

public class CentroControl implements Observador {

    @Override
    public String actualizar(String codigoBus, int posicion, String nombreParada) {
        return "[Control] " + codigoBus + " en " + nombreParada;
    }
    
}
