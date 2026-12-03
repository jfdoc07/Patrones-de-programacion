package co.edu.udistrital.abstractfactoryfinal;

public class NormativaTransporteEuropea implements IRegulacionLegal {

    @Override
    public boolean validarOperacion(String idVehiculo, String zona) {
        //Logica que evalue si puede circular en los registros europeos
        return true;
    }

    @Override
    public String obtenerResumenNormativa() {
        return "El vehiculo cuenta con la ITV vigente.";
    }
    
}
