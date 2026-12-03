package co.edu.udistrital.adapterfinal;

public class ConsoleOutput implements Out{

    @Override
    public void showText(String text) {
        System.out.println(text);
    }
    
}
