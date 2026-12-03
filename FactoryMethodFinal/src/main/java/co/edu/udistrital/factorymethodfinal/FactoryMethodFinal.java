package co.edu.udistrital.factorymethodfinal;

public class FactoryMethodFinal {

    public static void main(String[] args) {
        In input = new ConsoleInput();
        Out output = new ConsoleOutput();
        FabricaVehiculo fabrica;
        
        output.showText("Calculador de viajes con diferentes vehiculos");
        output.showText("Elegir vehiculo: \n1. Moto \n2. Carro \n3. Van");
        int seleccion = Integer.parseInt(input.getText());
        switch(seleccion){
            case 1:
                fabrica = new FabricaMoto();
                break;
            case 2:
                fabrica = new FabricaCarro();
                break;
            case 3:
                fabrica = new FabricaVan();
                break;
            default:
                throw new IllegalArgumentException("Seleccion invalida");
        }
        output.showText("Ingresar tarifa base:");
        double costoMinimo = Double.parseDouble(input.getText());
        output.showText("Ingresar distancia en km:");
        double distancia = Double.parseDouble(input.getText());
        output.showText("Ingresar costo por kilometro:");
        double costoDistancia = Double.parseDouble(input.getText());
        
        InfoViaje infoViaje = calcularViaje(fabrica, costoDistancia, distancia,
                                            costoMinimo);
        
        output.showText("Costo: " + infoViaje.costoViaje());
        output.showText(infoViaje.viajeConfirmado());
        
    }
    
    public static InfoViaje calcularViaje(FabricaVehiculo fabrica, double costoDistancia,
                                        double distancia, double costoMinimo){
        Vehiculo vehiculo = fabrica.crearVehiculo(costoDistancia, distancia,
                                                    costoMinimo);
        double costoTotal = vehiculo.calcularTarifa();
        String confirmacionViaje = vehiculo.realizarViaje();
        
        return new InfoViaje(costoTotal, confirmacionViaje);
        
    }
}
