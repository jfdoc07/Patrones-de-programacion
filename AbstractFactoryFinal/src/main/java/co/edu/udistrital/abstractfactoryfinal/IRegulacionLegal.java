package co.edu.udistrital.abstractfactoryfinal;

public interface IRegulacionLegal {
    boolean validarOperacion(String idVehiculo, String zona);
    String obtenerResumenNormativa();
}
