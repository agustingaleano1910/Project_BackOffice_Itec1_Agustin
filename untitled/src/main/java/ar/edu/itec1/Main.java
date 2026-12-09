package ar.edu.itec1;

import ar.edu.itec1.config.AppConfig;
import ar.edu.itec1.view.ConsoleExitException;

public class Main {
    public static void main(String[] args) {
        try {
            new AppConfig().build().show();
        } catch (ConsoleExitException e) {
            System.out.println("\nSaliendo...");
        }
    }
}
