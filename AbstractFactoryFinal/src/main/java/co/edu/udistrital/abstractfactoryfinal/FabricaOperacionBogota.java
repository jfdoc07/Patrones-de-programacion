package co.edu.udistrital.abstractfactoryfinal;

public class FabricaOperacionBogota implements FabricaOperacion {

    @Override
    public IMonedaPago crearMetodoPago(double monto) {
        return new PagoEnPesos(monto);
    }

    @Override
    public IRegulacionLegal crearRegulacionLegal() {
        return new NormativaTransporteBogota();
    }

    @Override
    public IPlanificadorRuta crearRevision() {
        return new PlanificadorRutaBogota();
    }
    
}
