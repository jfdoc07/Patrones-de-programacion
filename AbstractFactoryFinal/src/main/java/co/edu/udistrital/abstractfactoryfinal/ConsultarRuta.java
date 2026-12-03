package co.edu.udistrital.abstractfactoryfinal;

public record ConsultarRuta (
    String origen,
    String destino,
    String placa,
    String etiquetaAmbiental,
    int diaSemana // 1 = Lunes ... 7 = Domingo
) {}
