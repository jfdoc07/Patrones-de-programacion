package co.edu.udistrital.abstractfactoryfinal;

import java.util.List;

public record ResultadoRuta(
    boolean permitida,
    String resumenRuta,
    List<String> restriccionesDetectadas
) {}