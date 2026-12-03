package co.edu.udistrital.iteratorfinal;

public class IteratorFinal {

    public static void main(String[] args) {
        Out output = new ConsoleOutput();
        ColeccionesEstaciones coleccionEstacion = crearSistema();
        
        output.showText("Estaciones neuralgicas");
        contar(coleccionEstacion.crearIteradorNeuralgicas(), output);
        output.showText("Estaciones con mas congestion (>=100)");
        contar(coleccionEstacion.crearIteradorCongestionadas(100), output);
        output.showText("Estaciones de la troncal norte");
        contar(coleccionEstacion.crearIteradorTroncales("Norte"), output);
    }

    private static ColeccionesEstaciones crearSistema() {
        SistemaTransMilenio sistema = new SistemaTransMilenio();
        sistema.agregarEstacion(new Estacion("Portal Norte", "Norte", 120, true));
        sistema.agregarEstacion(new Estacion("Calle 100", "Norte", 45, false));
        sistema.agregarEstacion(new Estacion("Calle 72", "Norte", 80, true));
        sistema.agregarEstacion(new Estacion("Portal Sur", "Sur", 200, true));
        sistema.agregarEstacion(new Estacion("Restrepo", "Sur", 60, false));
        sistema.agregarEstacion(new Estacion("Portal Américas", "Américas", 150, true));
        sistema.agregarEstacion(new Estacion("Banderas", "Américas", 90, false));
        return sistema;
    }
    
    private static void contar(IteradorEstaciones iterador, Out output) {
        int total = 0;
        while (iterador.hayMas()) {
            Estacion e = iterador.getSiguiente();
            output.showText(e.nombre() + ": " + e.pasajeros());
            total += e.pasajeros();
        }
        System.out.println("Total: " + total);
    }
    
}
