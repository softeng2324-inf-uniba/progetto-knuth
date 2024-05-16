package it.uniba.app;

import java.io.InputStreamReader;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
/**
* Classe Control 
* Classe che contiene i comandi invocabili dall'utente, definendo quindi la logica dell'applicazione.
*/
public class Comandi {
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
     * @param partitaInCorso
    */
    public void setPartitaInCorso(final boolean partitaInCorso) {
        this.partitaInCorso = partitaInCorso;
    }
        /**
         * Funzione per la richiesta del colore con il quale il giocatore desidera giocare.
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
                Pedina pedinaIniziale1 = new Pedina(isRosso);
                tavoliere[INDICESEI][INDICEZERO].setPedina(pedinaIniziale1);
                Pedina pedinaIniziale2 = new Pedina(!isRosso);
                tavoliere[INDICEZERO][INDICEZERO].setPedina(pedinaIniziale2);
                Pedina pedinaIniziale3 = new Pedina(isRosso);
                tavoliere[INDICEZERO][INDICESEI].setPedina(pedinaIniziale3);
                Pedina pedinaIniziale4 = new Pedina(!isRosso);
                tavoliere[INDICESEI][INDICESEI].setPedina(pedinaIniziale4);
                tavolierePartita.setTavoliere(tavoliere);
         }
    }
    /**
     * Funzioni per comando /esci. 
     * @return 
     */
    public String getS() {
        Scanner scan = new Scanner(new InputStreamReader(System.in));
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
     * funzione per chiedere all'utente se è sicuro di voler chiudere il gioco. 
     * @return 
     */
    public boolean areYouSure() {
        yesAlias = setYesAlias();
        noAlias = setNoAlias();

        System.out.println("Sei sicuro di chiudere il gioco? "); 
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
        if (partitaInCorso) {
            scelta = areYouSure();
            if (!scelta)  {
                System.out.println("Ritorno alla partita in corso...");
            } else {
                System.out.println("Chiusura della partita in corso...");
                totalExit();
            }
        }   else {
            System.out.println("Non puoi uscire da una partita mai iniziata. ");
        }
        partitaInCorso = false;
    }
    /**
     * Funzione che restituisce la variabile tavolierePartita.
     * @return 
     */
    public Tavoliere getTavolierePartita() {
        return tavolierePartita;
    }
}
