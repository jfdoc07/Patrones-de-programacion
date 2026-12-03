package co.edu.udistrital.decoratorfinal;

public class ViajeBasico implements Viaje{
    private double costo;

    public ViajeBasico(double costo) {
        this.costo = costo;
    }
    
    public double getCosto(){
        return costo;
    }
    
    public String getDescripcion(){
        return "Viaje basico";
    }
}
