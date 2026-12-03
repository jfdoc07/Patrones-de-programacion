package co.edu.udistrital.abstractfactoryfinal;

public interface FabricaOperacion {
    
    IMonedaPago crearMetodoPago(double monto);
    IRegulacionLegal crearRegulacionLegal();
    IPlanificadorRuta crearRevision();
    
}
