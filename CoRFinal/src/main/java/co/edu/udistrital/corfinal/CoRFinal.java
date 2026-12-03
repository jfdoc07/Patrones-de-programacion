package co.edu.udistrital.corfinal;

public class CoRFinal {

    public static void main(String[] args) {
        Out output = new ConsoleOutput();

        ManejadorSolicitud documento = new ValidadorDocumento();
        ManejadorSolicitud zona = new ValidadorZona();
        ManejadorSolicitud capacidad = new ValidadorCapacidad(4);
        ManejadorSolicitud saldo = new ValidadorSaldo();

        // Paso 2: enlazar uno a uno
        documento.setSiguiente(zona);
        zona.setSiguiente(capacidad);
        capacidad.setSiguiente(saldo);

        // Paso 3: la cadena empieza en el primer eslabón
        ManejadorSolicitud cadena = documento;

        output.showText(cadena.gestionar(
                new SolicitudViaje("Luis", "", "Bogotá", 2, 30000, 18000)));
        output.showText(cadena.gestionar(
                new SolicitudViaje("Marta", "7080901", "Tunja", 1, 30000, 18000)));
        output.showText(cadena.gestionar(
                new SolicitudViaje("Pedro", "5566778", "Soacha", 6, 30000, 18000)));
        output.showText(cadena.gestionar(
                new SolicitudViaje("Sara", "9988776", "Chía", 3, 5000, 18000)));
    }
}
