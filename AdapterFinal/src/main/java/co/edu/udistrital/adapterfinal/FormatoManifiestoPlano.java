package co.edu.udistrital.adapterfinal;

import java.util.List;

public class FormatoManifiestoPlano {
    public String generarRegistroPlano(List<String[]> filas, char separador) {
        StringBuilder sb = new StringBuilder();
        for (String[] fila : filas) {
            sb.append(String.join(String.valueOf(separador), fila)).append("\n");
        }
        return sb.toString().trim();
    }
}
