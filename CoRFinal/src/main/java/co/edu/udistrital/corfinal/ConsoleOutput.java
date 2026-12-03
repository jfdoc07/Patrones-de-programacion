package co.edu.udistrital.corfinal;

public class ConsoleOutput implements Out{

    @Override
    public void showText(String message) {
        System.out.println(message);
    }
    
}
