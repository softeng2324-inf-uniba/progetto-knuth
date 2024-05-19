package it.uniba.app;
import static it.uniba.app.App.SCAN;
/**
 * Class boundary
 * Classe per l'implementazione della interfaccia utente.
 */
public class InterfacciaUtente {
    private String s; //comando scritto da linea di comando
    private final String regComando;
    private final String regFlag;

    /**
     * Definizione delle strutture di comando e di flag.
     */
    public InterfacciaUtente() {
        this.regFlag = "[-]{1,2}[a-zA-Z]+";
        this.regComando = "[/]{1}[a-zA-Z]+";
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

    /*
     * Funzione per la lettura di una stringa.
     * @return s
     */
    /*public String getS() {
        try (scan; scan) {
            s = scan.nextLine();
        } catch (Exception e) {
            System.out.println("Errore uff");
        }
        return s;
    }*/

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
        Comandi comando = new Comandi();
        Tavoliere tavoliere = new Tavoliere();
        System.out.print("Scrivere comando o flag : ");
        this.s = SCAN.nextLine();
        if (isACommand(s)) {
            switch (s) {
                case "/help":
                    comando.help();
                    break;
                case "/gioca":
                    comando.gioca();
                    break;
                case "/vuoto":
                    tavoliere.tavoliereVuoto();
                    break;
                case "/tavoliere":
                    //comando.tavoliereAttuale();
                    break;
                case "/qualimosse":
                    //comando.qualimosse();
                    break;
                case "/abbandona":
                    //comando.abbandona();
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
}
