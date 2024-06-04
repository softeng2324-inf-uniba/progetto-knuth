package it.uniba.app.Main;

import java.util.Scanner;

import it.uniba.app.Dynamics.Comandi;
import it.uniba.app.UI.InterfacciaUtente;

/**
 * Main class of the application.
 */
public final class App {

    /**
     * Get a greeting sentence.
     * @return the "Hello World!" string.
     */
    public String getGreeting() {
        return "Hello World!!!";
    }

    public static final Scanner SCAN = new Scanner(System.in, "UTF-8");
    /**
     * Entrypoint of the application.
     * @param args command line arguments
     */
    public static void main(final String[] args) {
        try (SCAN) {
            InterfacciaUtente u = InterfacciaUtente.getInstance();
            u.messageIntroduction();
            Comandi primoComando = new Comandi();
            primoComando.help();
            do {
                u.executeCommands();
            } while (true);
        }
    }
}
