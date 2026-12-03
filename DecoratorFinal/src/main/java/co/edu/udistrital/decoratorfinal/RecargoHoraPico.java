package co.edu.udistrital.decoratorfinal;

public class RecargoHoraPico extends DecoradorViaje {

    public RecargoHoraPico(Viaje viaje, double recargo) {
        super(viaje, recargo);
    }

    @Override
    public String getDescripcion() {
        return viaje.getDescripcion() + " + recargo por hora pico";
    }
    
}
