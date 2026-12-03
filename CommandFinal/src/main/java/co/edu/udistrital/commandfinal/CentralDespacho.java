package co.edu.udistrital.commandfinal;

import java.util.ArrayDeque;
import java.util.Deque;

public class CentralDespacho {
    private final Deque<ComandoViaje> historial = new ArrayDeque<>();

    public String despachar(ComandoViaje comando) {
        String respuesta = comando.ejecutar();
        historial.push(comando);
        
        return respuesta;
    }

    public String deshacerUltimo() {
        String respuesta = "Sin respuesta";
        if (!historial.isEmpty()) {
            respuesta = historial.pop().deshacer();
        }
        return respuesta;
    }
}
