package co.edu.udistrital.bridgefinal;

public class ConsoleOutput implements Out{

    @Override
    public void showText(String text) {
        System.out.println(text);
    }
    
}
