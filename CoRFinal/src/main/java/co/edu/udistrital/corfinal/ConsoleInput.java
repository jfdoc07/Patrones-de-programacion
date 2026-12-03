package co.edu.udistrital.corfinal;

import java.util.Scanner;

public class ConsoleInput implements In {
    private Scanner sc;

    public ConsoleInput() {
        sc = new Scanner(System.in);
    }
            
    @Override
    public String getText() {
        return sc.nextLine();
    }
    
}
