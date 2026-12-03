package co.edu.udistrital.commandfinal;

public class CommandFinal {

    public static void main(String[] args) {
        Out output = new ConsoleOutput();
        ServicioViaje servicio = new ServicioViaje();
        CentralDespacho central = new CentralDespacho();
        
        output.showText(central.despachar(new SolicitarViaje(servicio, "Ana", 
                "Chapinero", "El Dorado")));
        output.showText(central.despachar(new SolicitarViaje(servicio, "Luis", 
                "Usaquen", "Centro")));
        output.showText(central.deshacerUltimo());
    }
}
