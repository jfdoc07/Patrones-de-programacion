package co.edu.udistrital.decoratorfinal;

public class DescuentoFidelidad extends DecoradorViaje{

    public DescuentoFidelidad(Viaje viaje, double recargo) {
        super(viaje, recargo);
    }

    @Override
    public String getDescripcion() {
        return viaje.getDescripcion() + " + descuento por fidelidad ";
    }
    
}
