package co.edu.udistrital.decoratorfinal;

public class ConsoleOutput implements Out{

    @Override
    public void showText(String message) {
        System.out.println(message);
    }
    
}
