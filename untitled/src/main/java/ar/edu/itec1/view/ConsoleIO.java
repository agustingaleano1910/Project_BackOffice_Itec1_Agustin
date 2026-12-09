package ar.edu.itec1.view;

import java.util.NoSuchElementException;
import java.util.Scanner;

/** Entrada y salida de la app por consola, sin frameworks. */
public class ConsoleIO {

    private final Scanner scanner = new Scanner(System.in);
    private boolean entradaCerrada;

    public void println(String texto) { System.out.println(texto); }
    public void print(String texto) { System.out.print(texto); }

    public String readLine(String mensaje) {
        print(mensaje);
        if (entradaCerrada) throw new ConsoleExitException();

        try {
            return scanner.nextLine().trim();
        } catch (NoSuchElementException | IllegalStateException e) {
            entradaCerrada = true;
            println("\n[Entrada finalizada: cerrando la aplicación.]");
            throw new ConsoleExitException();
        }
    }

    public int readInt(String mensaje, int min, int max) {
        while (true) {
            String valor = readLine(mensaje);
            try {
                int numero = Integer.parseInt(valor);
                if (numero >= min && numero <= max) return numero;
                println("Opción fuera de rango.");
            } catch (NumberFormatException e) {
                println("Ingrese un número.");
            }
        }
    }

    public void pause() { readLine("\nENTER para continuar..."); }
}
