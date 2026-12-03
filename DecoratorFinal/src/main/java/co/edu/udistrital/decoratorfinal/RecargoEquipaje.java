package co.edu.udistrital.decoratorfinal;

public class RecargoEquipaje extends DecoradorViaje {

    public RecargoEquipaje(Viaje viaje, double recargo) {
        super(viaje, recargo);
    }

    @Override
    public String getDescripcion() {
        return viaje.getDescripcion() + " + recargo por equipaje";
    }

}
