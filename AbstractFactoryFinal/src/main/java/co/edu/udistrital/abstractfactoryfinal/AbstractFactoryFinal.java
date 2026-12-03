package co.edu.udistrital.abstractfactoryfinal;

public class AbstractFactoryFinal {

    public static void main(String[] args) {
        Out output = new ConsoleOutput();

        FabricaOperacion fabricaColombia = new FabricaOperacionBogota();
        FabricaOperacion fabricaEuropa = new FabricaOperacionEuropa();

        //Reglas externas para consultar, es posible recibir los datos de otro lugar
        ConsultarRuta consultaBogota = new ConsultarRuta(
                "Chapinero",
                "Centro",
                "ABC-123",
                "NO_APLICA",
                4 // Lunes
        );

        ConsultarRuta consultaEuropa = new ConsultarRuta(
                "Sol",
                "Chamartin",
                "9876-XYZ",
                "B",
                2
        );

        realizarViaje(fabricaColombia, output, consultaBogota);
        realizarViaje(fabricaEuropa, output, consultaEuropa);

    }

    public static void realizarViaje(FabricaOperacion fabrica, Out output, 
                                        ConsultarRuta consulta) {
        IRegulacionLegal regulacion = fabrica.crearRegulacionLegal();
        IMonedaPago monedaPago = fabrica.crearMetodoPago(100);
        IPlanificadorRuta planificador = fabrica.crearRevision();

        ResultadoRuta resultado = planificador.evaluarRuta(consulta);

        output.showText(regulacion.obtenerResumenNormativa());
        output.showText("Ruta permitida: " + resultado.permitida());
        output.showText(resultado.resumenRuta());
        for (int i = 0; i < resultado.restriccionesDetectadas().size(); i++) {
            output.showText(resultado.restriccionesDetectadas().get(i) + "\n");
        }
        if(resultado.permitida()){
            output.showText(monedaPago.procesarPago());
        }
    }
}
