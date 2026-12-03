package co.edu.udistrital.adapterfinal;

public class AdapterFinal {

    public static void main(String[] args) {
        Out output = new ConsoleOutput();
        ExportadorManifiesto exportador = new AdaptadorManifiestoPlano(new FormatoManifiestoPlano(), '|', true);
        
        ManifiestoViaje manifiesto = new ManifiestoViaje(
                "Angel",
                "William", 
                "79012345", 
                "Tubos de PVC", 
                14.6, 
                "Mosquera", 
                "Tocancipa");
        
        String manifiestoExportado = exportador.exportar(manifiesto);
        output.showText(manifiestoExportado);
    }
}
