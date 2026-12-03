package co.edu.udistrital.factorymethodfinal;

import java.util.Scanner;

public class ConsoleInput implements In{

    protected Scanner sc;
    
    public ConsoleInput(){
        sc = new Scanner(System.in);
    }
    @Override
    public String getText() {
        return sc.nextLine();
    }
    
}
