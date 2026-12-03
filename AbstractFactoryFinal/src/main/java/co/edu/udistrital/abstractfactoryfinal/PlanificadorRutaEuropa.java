package co.edu.udistrital.abstractfactoryfinal;

import java.util.ArrayList;
import java.util.List;

public class PlanificadorRutaEuropa implements IPlanificadorRuta {

    @Override
    public ResultadoRuta evaluarRuta(ConsultarRuta consulta) {
        List<String> restricciones = new ArrayList<>();

        String etiqueta = consulta.etiquetaAmbiental();
        if (etiqueta == null || etiqueta.isBlank() || etiqueta.equalsIgnoreCase("SIN_ETIQUETA") || etiqueta.equalsIgnoreCase("B")) {
            restricciones.add("Acceso restringido a Zona de Bajas Emisiones (ZBE) por etiqueta ambiental: " + etiqueta);
        }

        boolean permitida = restricciones.isEmpty();
        String resumen = "Ruta Europa (ZBE): " + consulta.origen() + " -> " + consulta.destino();
        return new ResultadoRuta(permitida, resumen, restricciones);
    }
}