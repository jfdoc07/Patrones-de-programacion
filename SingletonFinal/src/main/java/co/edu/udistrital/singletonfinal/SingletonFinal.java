package co.edu.udistrital.singletonfinal;

public class SingletonFinal {

    public static void main(String[] args) {
        Out output = new ConsoleOutput();

        //El admin tiene una referencia al objeto único
        ModificadorTarifa modTarifa = ModificadorTarifa.getInstancia();

        //Suponiendo dos usuarios que realizan una solicitud...
        ModificadorTarifa modTarifa1 = ModificadorTarifa.getInstancia();
        ModificadorTarifa modTarifa2 = ModificadorTarifa.getInstancia();

        Tarifa tarifa1 = new Tarifa(8000, 3.4, 10, modTarifa1);
        double valorTarifa1 = tarifa1.calcularTarifa();
        output.showText(String.valueOf(valorTarifa1));

        //El Admin cambia en algún punto la tarifa
        modTarifa.setModificador(1.6);

        Tarifa tarifa2 = new Tarifa(7600, 4.9, 14, modTarifa2);
        double valorTarifa2 = tarifa2.calcularTarifa();
        output.showText(String.valueOf(valorTarifa2));

    }
}

