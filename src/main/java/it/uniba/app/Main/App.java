package it.uniba.app.Main;

import java.util.Scanner;

import it.uniba.app.Dynamics.ListaComandi;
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
    /**
     * Entrypoint of the application.
     * @param args command line arguments
     */
    public static void main(final String[] args) {
        Scanner scan = new Scanner(System.in, "UTF-8");
        try (scan) {
            InterfacciaUtente u = InterfacciaUtente.getInstance();
            u.messageIntroduction();
            ListaComandi primoComando = new ListaComandi();
            primoComando.help();
            do {
                u.executeCommands(scan);
            } while (true);
        }
    }
}
