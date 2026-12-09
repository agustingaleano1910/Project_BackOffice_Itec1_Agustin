package ar.edu.itec1.view;

/**
 * Se lanza cuando la consola se queda sin entrada (por ejemplo, al ejecutar
 * la app con la entrada redirigida). El main la atrapa para cerrar limpio.
 */
public class ConsoleExitException extends RuntimeException {

    public ConsoleExitException() {
        super("Fin de la entrada de consola");
    }
}
