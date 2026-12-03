package co.edu.udistrital.compositefinal;

public class ConsoleOutput implements Out{

    @Override
    public void showText(String text) {
        System.out.println(text);
    }
    
}
