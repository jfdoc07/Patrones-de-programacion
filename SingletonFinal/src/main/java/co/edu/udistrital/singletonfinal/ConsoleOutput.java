package co.edu.udistrital.singletonfinal;

public class ConsoleOutput implements Out{

    @Override
    public void showText(String text) {
        System.out.println(text);
    }
    
}
