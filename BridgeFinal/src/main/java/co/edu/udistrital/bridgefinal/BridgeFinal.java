package co.edu.udistrital.bridgefinal;

public class BridgeFinal {

    public static void main(String[] args) {
        Out output = new ConsoleOutput();

        Vehiculo carro = new CarroParticular(140);
        Vehiculo taxi = new Taxi(120);
        Vehiculo van = new Van(100);

        DatosViaje datosViaje;

        String origen = "aeropuerto";
        String destino = "UDistrital";

        TipoServicio servicioBasico = new ServicioBasico(carro, 1);
        servicioBasico.setVehiculo(taxi);
        datosViaje = servicioBasico.solicitar(origen, destino, 8);
        output.showText(datosViaje.info());
        output.showText(String.valueOf(datosViaje.costo()));
        output.showText(String.valueOf(datosViaje.km()));

        TipoServicio servicioCarga = new ServicioCarga(van, 0.95);

        datosViaje = servicioCarga.solicitar(origen, destino, 11);

        output.showText(datosViaje.info());
        output.showText(String.valueOf(datosViaje.costo()));
        output.showText(String.valueOf(datosViaje.km()));
    }
}
