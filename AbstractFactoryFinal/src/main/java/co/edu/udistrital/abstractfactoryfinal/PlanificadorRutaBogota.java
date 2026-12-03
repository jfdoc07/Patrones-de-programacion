package co.edu.udistrital.abstractfactoryfinal;

import java.util.ArrayList;
import java.util.List;

public class PlanificadorRutaBogota implements IPlanificadorRuta {

    @Override
    public ResultadoRuta evaluarRuta(ConsultarRuta consulta) {
        List<String> restricciones = new ArrayList<>();

        char ultimoCaracter = consulta.placa().charAt(consulta.placa().length() - 1);
        if (Character.isDigit(ultimoCaracter)) {
            int digito = Character.getNumericValue(ultimoCaracter);
            boolean esDiaImpar = (consulta.diaSemana() % 2) != 0;
            boolean digitoEsImpar = (digito % 2) != 0;

            if (esDiaImpar == digitoEsImpar) {
                restricciones.add("Posible restriccion local de circulación (pico y placa) para placa terminada en " + digito);
            }
        }

        boolean permitida = restricciones.isEmpty();
        String resumen = "Ruta Bogota: " + consulta.origen() + " -> " + consulta.destino();
        return new ResultadoRuta(permitida, resumen, restricciones);
    }
}
