package co.edu.udistrital.adapterfinal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AdaptadorManifiestoPlano implements ExportadorManifiesto {

    private final FormatoManifiestoPlano formatoManifiesto;
    private final char delimitador;
    private final boolean incluirEncabezado;

    public AdaptadorManifiestoPlano(FormatoManifiestoPlano formatoManifiesto, char delimitador,
            boolean incluirEncabezado) {
        this.formatoManifiesto = formatoManifiesto;
        this.delimitador = delimitador;
        this.incluirEncabezado = incluirEncabezado;
    }

    @Override
    public String exportar(ManifiestoViaje manifiesto) {
        List<String[]> filas = new ArrayList<>();

        if (incluirEncabezado) {
            filas.add(new String[]{
                "TITULAR",
                "CONDUCTOR",
                "DOCUMENTO",
                "MERCANCIA",
                "PESO",
                "ORIGEN",
                "DESTINO"
            });
        }

        filas.add(new String[]{
            manifiesto.titular().trim().toUpperCase(Locale.ROOT),
            manifiesto.conductor().trim().toUpperCase(Locale.ROOT),
            manifiesto.documento().trim(),
            manifiesto.mercancia().trim().toUpperCase(Locale.ROOT),
            String.format(Locale.US, "%.2f", manifiesto.peso()),
            manifiesto.origen().trim().toUpperCase(Locale.ROOT),
            manifiesto.destino().trim().toUpperCase(Locale.ROOT)
        });

        return formatoManifiesto.generarRegistroPlano(filas, delimitador);
    }
}
