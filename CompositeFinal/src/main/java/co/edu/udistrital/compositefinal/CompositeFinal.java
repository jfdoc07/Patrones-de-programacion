package co.edu.udistrital.compositefinal;

public class CompositeFinal {

    public static void main(String[] args) {
        Out output = new ConsoleOutput();
        
        //Crear ruta compuesta
        RutaCompuesta rutaTransMilenio = new RutaCompuesta("Ruta en trasto");
        rutaTransMilenio.agregar(new Tramo("TransMilenio", "Pradera", 
                "Distrito Grafiti", 0.8, 3550));
        rutaTransMilenio.agregar(new Tramo("TransMilenio", "Distrito Grafiti", 
                "Avenida 39 temporal", 20.4, 0));
        
        RutaCompuesta viajeALaUniversidad = new RutaCompuesta("Viaje a la uni");
        viajeALaUniversidad.agregar(new Tramo("Bus intermunicipal", "Mosquera",
                "Pradera", 25, 6200));
        viajeALaUniversidad.agregar(rutaTransMilenio);
        
        InfoRuta infoRuta = viajeALaUniversidad.obtenerInfo();
        
        mostrarDatos(infoRuta, output);
    }
    
    public static void mostrarDatos(InfoRuta infoRuta, Out output){
        output.showText(infoRuta.nombre());
        output.showText(String.valueOf(infoRuta.costo()));
        output.showText(String.valueOf(infoRuta.distanciaKm()));
        
        for(InfoRuta hijo: infoRuta.detalle()){
            mostrarDatos(hijo, output);
        }
    }
    
}
