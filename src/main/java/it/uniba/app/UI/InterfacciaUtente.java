package it.uniba.app.UI;
import static it.uniba.app.Main.App.SCAN;

import it.uniba.app.Components.Tavoliere;
import it.uniba.app.Dynamics.Comandi;
/**
 * Class boundary
 * Classe per l'implementazione della interfaccia utente.
 */
public final class InterfacciaUtente {
    private String s; //comando scritto da linea di comando
    private final String regComando;
    private final String regFlag;
    private final Comandi comando = new Comandi();
    private Tavoliere tavolierePartita = new Tavoliere();
    private boolean turnoRosso = true;
    private static final InterfacciaUtente INSTANCE = new InterfacciaUtente();

    /**
     * Definizione delle strutture di comando e di flag.
     */
    private InterfacciaUtente() {
        this.regFlag = "[-]{1,2}[a-zA-Z]+";
        this.regComando = "[/]{1}[a-zA-Z]+";
    }
    /**
     * Design Pattern "Singleton" per l'univocità dell'istanza.
     * @return
     */
    public static InterfacciaUtente getInstance() {
        return INSTANCE;
    }
    /**
     * Funzione con il messaggio di avvio app.
     */
    public void messageIntroduction() {
        System.out.println("ATAXX");
        System.out.print("Il gioco è composto da un tavoliere di 49 caselle con pedine rosse e blu,");
        System.out.println(" inizia \nil colore rosso e si gioca a turno.");
        System.out.println("La mossa può essere di 2 tipi:");
        System.out.println("a. Aggiunge una nuova pedina a fianco ad un'altra tua pedina.");
        System.out.println("b. Sposta una tua pedina, saltando di due posizioni se la casella d'arrivo è vuota.");
        System.out.print("Al termine della mossa, le pedine avversarie adiacenti alla nostra");
        System.out.println(" vengono girate \ndal lato del nostro colore.\n");
    }

    /**
     * Funzione per veficare che la stringa abbia la struttura di un comando.
     * @param str
     * @return
     */
    public boolean isACommand(final String str) {
        boolean match = str.matches(regComando);
        return match;
    }

    /**
     * Funzione per veficare che la stringa abbia la struttura di una flag.
     * @param str
     * @return
     */
    public boolean isAFlag(final String str) {
        boolean match = str.matches(regFlag);
        return match;
    }

    /**
     * Funzione che rimanda ad ogni comando in base alla stringa scritta dall'utente.
     */
    public void executeCommands() {
        System.out.print("Scrivere comando o una flag : ");
        this.s = SCAN.nextLine();
        if (isACommand(s)) {
            switch (s) {
                case "/help":
                    comando.help();
                    break;
                case "/gioca":
                    comando.gioca(tavolierePartita);
                    System.out.println("Inizia il rosso.");
                    comando.tavoliereAttuale(tavolierePartita);
                    break;
                case "/vuoto":
                    tavolierePartita.tavoliereVuoto();
                    break;
                case "/tavoliere":
                    comando.tavoliereAttuale(tavolierePartita);
                    break;
                case "/qualimosse":
                    comando.qualimosse(tavolierePartita, turnoRosso);
                    break;
                case "/abbandona":
                    comando.abbandona(tavolierePartita, turnoRosso);
                    break;
                case "/esci":
                    comando.esci();
                    break;
                default:
                    System.out.println("Comando non riconosciuto, verifica che sia scritto correttamente.");
                    break;
            }
        } else {
            if (isAFlag(s)) {
                if ("--help".equals(s) || "-h".equals(s)) {
                    comando.help();
                } else {
                    System.out.println("Flag non riconosciuta, verifica che sia scritta correttamente.");
                }
            } else {
                System.out.println("Formato comando/flag non valido (/, - o -- seguito da parola chiave)");
            }
        }
    }
    /**
     * Restituisce il colore che deve effettuare il turno corrente.
     * @return
     */
    public String isTurnoRosso() {
        String color;
        if (turnoRosso) {
            color = "Rosso";
        } else {
            color = "Blu";
        }
        return color;
    }
}
