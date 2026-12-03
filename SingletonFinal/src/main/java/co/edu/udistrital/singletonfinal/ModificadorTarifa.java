package co.edu.udistrital.singletonfinal;

public class ModificadorTarifa {
    
    private static ModificadorTarifa instancia;
    private volatile double modificador;
    
    private ModificadorTarifa(){
        modificador = 1.0;
    }
    
    public static ModificadorTarifa getInstancia(){
        if(instancia == null){
            instancia = new ModificadorTarifa();
        }
        return instancia;
    }
    
    public void setModificador(double modificador){
        if(modificador <= 0){
            throw new IllegalArgumentException("El modificador debe ser positivo");
        }
        this.modificador = modificador;
    }
    
    public double getModificador(){
        return modificador;
    }
}
