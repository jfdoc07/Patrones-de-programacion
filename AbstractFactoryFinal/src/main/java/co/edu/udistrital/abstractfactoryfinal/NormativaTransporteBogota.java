package co.edu.udistrital.abstractfactoryfinal;

public class NormativaTransporteBogota implements IRegulacionLegal{

    @Override
    public boolean validarOperacion(String idVehiculo, String zona) {
        //Logica que evalue si puede circular en los registros colombianos
        return true;
    }

    @Override
    public String obtenerResumenNormativa() {
        return "El vehiculo cuenta con la tecnicomecanica y el SOAT vigentes.";
    }
    
}
