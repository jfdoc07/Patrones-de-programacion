package co.edu.udistrital.decoratorfinal;

public class DecoratorFinal {

    public static void main(String[] args) {
        Out output = new ConsoleOutput();
        
        Viaje base = new ViajeBasico(9000);
        Viaje fidelidad = new DescuentoFidelidad(base, 0.95);
        Viaje horaPico = new RecargoHoraPico(fidelidad, 1.08);
        Viaje equipaje = new RecargoEquipaje(horaPico, 1.1);
        
        output.showText(base.getDescripcion());
        output.showText(String.valueOf(base.getCosto()));
        output.showText(fidelidad.getDescripcion());
        output.showText(String.valueOf(fidelidad.getCosto()));
        output.showText(horaPico.getDescripcion());
        output.showText(String.valueOf(horaPico.getCosto()));
        output.showText(equipaje.getDescripcion());
        output.showText(String.valueOf(equipaje.getCosto()));
    }
}
