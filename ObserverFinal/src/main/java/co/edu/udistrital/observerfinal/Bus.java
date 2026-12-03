package co.edu.udistrital.observerfinal;

import java.util.ArrayList;
import java.util.List;

public class Bus implements Sujeto {

    private final String codigo;
    private final List<String> ruta;
    private int posicion = 0;
    private final List<Observador> observadores = new ArrayList<>();

    public Bus(String codigo, List<String> ruta) {
        this.codigo = codigo;
        this.ruta = ruta;
    }

    public String avanzar() {
        if (posicion < ruta.size() - 1) {
            posicion++;
            return notificar();
        }
        return "";
    }

    @Override
    public void suscribir(Observador o) {
        observadores.add(o);
    }

    @Override
    public void desuscribir(Observador o) {
        observadores.remove(o);
    }

    @Override
    public String notificar() {
        StringBuilder resultado = new StringBuilder();
        for (Observador o : observadores) {
            resultado.append(o.actualizar(codigo, posicion, ruta.get(posicion)))
                    .append("\n");
        }
        return resultado.toString().trim();
    }
}
