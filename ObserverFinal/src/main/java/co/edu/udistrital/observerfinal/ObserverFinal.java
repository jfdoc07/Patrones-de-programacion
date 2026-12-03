package co.edu.udistrital.observerfinal;

import java.util.Arrays;

public class ObserverFinal {

    public static void main(String[] args) {
        Out output = new ConsoleOutput();
        
        Bus bus = new Bus("B-51", Arrays.asList(
                "Portal Norte", "Calle 100", "Calle 72", "Calle 45", "Museo Nacional"));
        bus.suscribir(new CentroControl());
        bus.suscribir(new Paradero("Calle 45", 3));
        bus.suscribir(new AppPasajero("Laura", 4));

        for (int i = 0; i < 4; i++) {
            output.showText(bus.avanzar());
        }
    }
}
