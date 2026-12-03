package co.edu.udistrital.decoratorfinal;

public abstract class DecoradorViaje implements Viaje{

    protected final Viaje viaje;
    protected double recargo;

    public DecoradorViaje(Viaje viaje, double recargo) {
        this.viaje = viaje;
        this.recargo = recargo;
    }
    
    @Override
    public double getCosto() {
        return viaje.getCosto() * recargo;
    }
    
}
