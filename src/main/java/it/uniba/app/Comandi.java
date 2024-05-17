package it.uniba.app;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
/**
 * Classe Control
 * Classe che contiene i comandi invocabili dall'utente, definendo quindi la logica dell'applicazione.
*/
public class Comandi {
    /**
     * Mostra a schermo l'elenco dei comandi e le sue funzionalita'
     */
    public void help() {
        System.out.println("I comandi a tua disposizione sono i seguenti:");
        System.out.println("/gioca : il comando mostra il tavoliere con le pedine in posizione iniziale se nessuna partita e' in corso.");
        System.out.println("/vuoto : il comando mostra il tavoliere con 49 caselle vuote e con righe e colonne numerate.");
        System.out.println("/tavoliere : il comando suggerisce /gioca se la partita non e' inziata,");
        System.out.println("             in caso contrario mostra la posizione delle pedine sul tavoliere.");
        System.out.println("/qualimosse : il comando suggerisce /gioca se la partita non e' inziata ,mentre se il gioco e' iniziato,");
        System.out.println("\t      mostra le mosse che puo' svolgere un giocatore evidenziando:");
        System.out.println("\t     1. In giallo le caselle raggiungibili con mosse che generano una nuova pedina;");
        System.out.println("\t     2. In arancione le caselle raggiungibili con mosse che contengono un salto;");
        System.out.println("\t     3. In rosa le caselle raggiungibili in entrambi i modi precedenti.");
        System.out.println("/abbandona : il comando permette di abbandonare una partita in base alla risposta da parte del giocatore.");
        System.out.println("\t     Se la conferma e' positiva, l'app annuncia che l'avversario e' il vincitore per causa abbandono,");
        System.out.println("\t     infine comunica il numero di pedine rimaste dell'avversario;");
        System.out.println("\t     Se la conferma e' negativa la partita continua normalmente.");
        System.out.println("/esci : il comando ti permette di uscire dal gioco e chiudere l'app in base alla risposta del giocatore:");
        System.out.println("\tSe la conferma e' positiva si chiude l'app;");
        System.out.println("\tSe la conferma e' negativa l'app si predispone a ricevere nuovi comandi.");
      }
    /**
    * Enumerativo per i colori dei due giocaatori.
    */
    public enum Colore {
        rosso,
        blu
    }
    static final int INDICEZERO = 0;
    static final int INDICESEI = 6;
    private Colore colore;
    private boolean partitaInCorso;
    private Tavoliere tavolierePartita = new Tavoliere();
    private final Caselle[][] tavoliere = tavolierePartita.getTavoliere();
    private boolean scelta;
    private Set<String> yesAlias;
    private Set<String> noAlias;
    private String s;
    /**
     * Funzione per impostare la variabile che indica se la partita è in corso oppure no.
     * @param isPartitaInCorso
     */
    public void setPartitaInCorso(final boolean isPartitaInCorso) {
        this.partitaInCorso = isPartitaInCorso;
    }
    /**
     * Funzione pre la richiesta del colore con il quale il giocatore desidera giocare.
     * @return
     */
    public boolean sceltaColore() {
        boolean riuscita = true;
        System.out.println("Con quale colore vuoi giocare questa partita?\n 1.Rosso; \n 2.Blu.");
        String r = getS();
        if (null == r) {
            System.out.println("Non e' stata scelta un'opzione valida, riprova.");
            riuscita = false;
        } else {
            switch (r) {
            case "1":
            case "Rosso":
            case "rosso":
                this.colore = Colore.rosso;
                break;
            case "2":
            case "Blu":
            case "blu":
                this.colore = Colore.blu;
                break;
            default:
                System.out.println("Non e' stata scelta un'opzione valida, riprova.");
                riuscita = false;
                break;
            }
        }
        return riuscita;
    }
    /**
     * Funzioni per il comando /gioca.
     */
    public void gioca() {
        boolean riuscita = sceltaColore();
        while (!riuscita) {
            riuscita = sceltaColore();
        }
        boolean isRosso = true;
        if (partitaInCorso) {
            System.out.println("Una partita e' gia' in corso, impossibile avviarne una nuova");
        } else {
            partitaInCorso = true;
            tavolierePartita = new Tavoliere();
            tavoliere[INDICESEI][INDICEZERO].setPedina(isRosso);
            tavoliere[INDICESEI][INDICEZERO].setPedinapresente(true);
            tavoliere[INDICEZERO][INDICEZERO].setPedina(!isRosso);
            tavoliere[INDICEZERO][INDICEZERO].setPedinapresente(true);
            tavoliere[INDICEZERO][INDICESEI].setPedina(isRosso);
            tavoliere[INDICEZERO][INDICESEI].setPedinapresente(true);
            tavoliere[INDICESEI][INDICESEI].setPedina(!isRosso);
            tavoliere[INDICESEI][INDICESEI].setPedinapresente(true);
            tavolierePartita.setTavoliere(tavoliere);
        }
    }
    /**
     * Funzioni per il comando /esci.
     * @return
     */
    public String getS() {
        Scanner scan = new Scanner(System.in, "UTF-8");
        s = scan.nextLine();
        return s;
    }
    /**
     * Funzione che imposta tutti i possibili alias per la risposta da utente "si".
     * @return
     */
    public Set<String> setYesAlias() {
        Set<String> yeAlias = new LinkedHashSet<>();
        yeAlias.add("yes");
        yeAlias.add("Yes");
        yeAlias.add("YES");
        yeAlias.add("si");
        yeAlias.add("Si");
        yeAlias.add("SI");
        yeAlias.add("y");
        yeAlias.add("Y");
        yeAlias.add("s");
        yeAlias.add("S");
        return yeAlias;
    }
    /**
     * Funzione che imposta tutti i possibili alias per la risposta da utente "no".
     * @return
     */
    public Set<String> setNoAlias() {
        Set<String> nAlias = new LinkedHashSet<>();
        nAlias.add("no");
        nAlias.add("No");
        nAlias.add("NO");
        nAlias.add("n");
        nAlias.add("N");
        return nAlias;
    }
    /**
     * Funzione per chiedere all'utente se è sicuro di voler chiudere il gioco.
     * @param stringaDaLeggere
     * @return
     */
    public boolean areYouSure(final String stringaDaLeggere) {
        yesAlias = setYesAlias();
        noAlias = setNoAlias();
        System.out.println(stringaDaLeggere);
        this.s = getS();
        scelta = yesAlias.contains(s);
        if (!scelta) {
            scelta = !(noAlias.contains(s));
        }
        return scelta;
    }
    /**
     * Funzione per chiudere definitivamente il gioco.
     */
    public void totalExit() {
        Runtime.getRuntime().halt(0);
    }
    /**
     * Funzione per uscire dal gioco.
     */
    public void esci() {
        scelta = areYouSure("Sei sicuro di chiudere il gioco? ");
        if (!scelta)  {
            System.out.println("Ritorno alla partita in corso...");
        } else {
            System.out.println("Chiusura della partita in corso...");
            totalExit();
        }
    }
    /**
     * Funzione che restituisce la variabile tavolierePartita.
     * @return
     */
    public Tavoliere getTavolierePartita() {
        Tavoliere tavolieretemp = new Tavoliere(this.tavolierePartita.getTavoliere());
        return tavolieretemp;
    }
    /**
     * Funzione per restituire la variabile che indica se la partita è in corso.
     * @return
     */
    public boolean isPartitaInCorso() {
        return partitaInCorso;
    }
}
