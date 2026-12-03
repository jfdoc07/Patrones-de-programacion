package co.edu.udistrital.abstractfactoryfinal;

public class PagoEnEuros implements IMonedaPago{

    private double monto;

    public PagoEnEuros(double monto) {
        this.monto = monto;
    }

    @Override
    public String procesarPago() {
        //Logica para procesar el pago en su respectiva pasarela
        return "Pago procesado por monto: " + monto + " EUR.";
    }
}
