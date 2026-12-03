package co.edu.udistrital.abstractfactoryfinal;

public class PagoEnPesos implements IMonedaPago {

    private double monto;

    public PagoEnPesos(double monto) {
        this.monto = monto;
    }
 
    @Override
    public String procesarPago() {
        //Logica para procesar el pago en su respectiva pasarela
        return "Pago procesado por monto: " + monto + " COP.";
    }
    
}
