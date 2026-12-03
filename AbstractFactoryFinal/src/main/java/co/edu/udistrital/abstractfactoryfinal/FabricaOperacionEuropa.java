package co.edu.udistrital.abstractfactoryfinal;

public class FabricaOperacionEuropa implements FabricaOperacion {

    @Override
    public IMonedaPago crearMetodoPago(double monto) {
        return new PagoEnEuros(monto);
    }

    @Override
    public IRegulacionLegal crearRegulacionLegal() {
        return new NormativaTransporteEuropea();
    }

    @Override
    public IPlanificadorRuta crearRevision() {
        return new PlanificadorRutaEuropa();
    }
    
}
