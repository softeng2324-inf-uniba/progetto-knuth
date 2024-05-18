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
    * Enumerativo per i colori dei due giocatori.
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
     * Mostra a schermo l'elenco dei comandi e le sue funzionalita'.
     */
    public void help() {
        System.out.println("I comandi a tua disposizione sono i seguenti:");
        System.out.println("/gioca: il comando mostra il tavoliere con le pedine in posizione iniziale");
        System.out.println("/vuoto: il comando mostra il tavoliere con 49 caselle vuote e righe e colonne numerate.");
        System.out.println("/tavoliere: il comando suggerisce /gioca se la partita non e' inziata,");
        System.out.println("            in caso contrario mostra la posizione delle pedine sul tavoliere.");
        System.out.println("/qualimosse: il comando suggerisce /gioca se la partita non e' inziata mentre se");
        System.out.println("\t      il gioco e' iniziato mostra le mosse che puo' svolgere un giocatore evidenziando:");
        System.out.println("\t     1. In giallo le caselle raggiungibili con mosse che generano una nuova pedina;");
        System.out.println("\t     2. In arancione le caselle raggiungibili con mosse che contengono un salto;");
        System.out.println("\t     3. In rosa le caselle raggiungibili in entrambi i modi precedenti.");
        System.out.println("/abbandona: il comando permette d'abbandonare il gioco in base");
        System.out.println("\t     alla risposta da parte dell'utente.");
        System.out.println("\t     Se la conferma e' positiva l'app annuncia che l'avversario e' il vincitore per");
        System.out.println("\t     causa abbandono e infine comunica il numero di pedine rimaste dell'avversario;");
        System.out.println("\t     Se la conferma e' negativa la partita continua normalmente.");
        System.out.println("/esci: il comando permette di uscire e chiudere l'app in base alla risposta del giocatore");
        System.out.println("\tSe la conferma e' positiva si chiude l'app;");
        System.out.println("\tSe la conferma e' negativa l'app si predispone a ricevere nuovi comandi.");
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
     * Funzione che stampa la situazione attuale del tavoliere.
     */
    public void tavoliereAttuale () {
        if(partitaInCorso){
            char letter = 'a';
        
            for(int j=0; j<tavolierePartita.getLATO(); j++)
            {
                System.out.print("  " + (letter) + " ");
                letter++;
            }
            System.out.print("\n");

            for(int j=0; j<tavolierePartita.getLATO(); j++)
            {
                System.out.print("|---");
            }
            System.out.print("|\n");

             for(int i=0; i<tavolierePartita.getLATO(); i++)
            {
                for(int j=0; j<tavolierePartita.getLATO(); j++)
                        {
                            if(!tavoliere[i][j].isPedinapresente()){
                            System.out.print("| " + "  ");
                            } else{
                                System.out.print("| " + tavoliere[i][j].getPedina().toString() + " ");
                            }
                        }
                System.out.print("| " + (i+1) +" \n");
                if(i != (tavolierePartita.getLATO()))
                  {
                      for(int j=0; j<tavolierePartita.getLATO(); j++)
                      {
                          System.out.print("|---");
                      }
                      System.out.print("|\n");
                   } 
            }
        } else {
            System.out.print("Nessuna partita in corso. Per iniziare una nuova partita utilizza il comando /gioca ");
        }
    }
     /**
     * Funzioni per la visualizzione delle mosse possibili per l'utente (/qualimosse).
     */
    public void qualimosse() {
        if (!this.partitaInCorso) {
            System.out.println("Non c'è alcuna partita in corso. Iniziane una digitando il comando /gioca.");
        } else {
            Set<Caselle> giallo = new LinkedHashSet<>();
            Set<Caselle> arancione = new LinkedHashSet<>();
            Set<Caselle> rosa = new LinkedHashSet<>();
            int lato = this.tavolierePartita.getLATO();
            Caselle[][] tavolieretemp = this.tavolierePartita.getTavoliere();
            for (int i = 0; i < lato; i++) {
                for (int j = 0; j < lato; j++) {
                    if (tavoliere[i][j].isPedinapresente()) {
                        if (confrontacolori(this.colore, tavolieretemp[i][j].getPedina().getColore())) {
                            int iInf;
                            int iSup;
                            int jInf;
                            int jSup;
                            if (i - 2 >= INDICEZERO) {
                                iInf = i - 2;
                            } else {
                                iInf = 0;
                            }
                            if (i + 2 <= INDICESEI) {
                                iSup = i + 2 + 1;
                            } else {
                                iSup = INDICESEI + 1;
                            }
                            if (j - 2 >= INDICEZERO) {
                                jInf = j - 2;
                            } else {
                                jInf = INDICEZERO;
                            }
                            if (j + 2 <= INDICESEI) {
                                jSup = j + 2 + 1;
                            } else {
                                jSup = INDICESEI + 1;
                            }
                            for (int m = iInf; m < iSup; m++) {
                                for (int n = jInf; n < jSup; n++) {
                                    int diffriga = Math.abs(m - i);
                                    int diffcolonna = Math.abs(n - j);
                                    if ((diffriga == 1 && diffcolonna != 2) || diffcolonna == 1 && diffriga != 2) {
                                        if (!tavolieretemp[m][n].isPedinapresente()) {
                                            if (!arancione.contains(tavolieretemp[m][n])) {
                                                giallo.add(tavolieretemp[m][n]);
                                            } else {
                                                arancione.remove(tavolieretemp[m][n]);
                                                rosa.add(tavolieretemp[m][n]);
                                            }
                                        }
                                    } else {
                                        if (Math.abs(m - i) == 2 || Math.abs(n - j) == 2) {
                                            if (!tavolieretemp[m][n].isPedinapresente()) {
                                                if (!giallo.contains(tavolieretemp[m][n])) {
                                                    arancione.add(tavolieretemp[m][n]);
                                                } else {
                                                    giallo.remove(tavolieretemp[m][n]);
                                                    rosa.add(tavolieretemp[m][n]);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            char letter = 'a';
            for (int j = 0; j < lato; j++) {
                System.out.print("  " + (letter) + " ");
                letter++;
            }
            System.out.print("\n");
            for (int j = 0; j < lato; j++) {
                System.out.print("|---");
            }
            System.out.print("|\n");
            for (int i = 0; i < lato; i++) {
                for (int j = 0; j < lato; j++) {
                    if (tavolieretemp[i][j].isPedinapresente()) {
                        System.out.print("|" + tavolieretemp[i][j].getPedina().toString());
                    } else {
                        if (giallo.contains(tavolieretemp[i][j])) {
                            System.out.print("|" + "\033[48;5;226m" + "   " + "\033[49m");
                        }
                        if (arancione.contains(tavolieretemp[i][j])) {
                            System.out.print("|" + "\033[48;5;208m" + "   " + "\033[49m");
                        }
                        if (rosa.contains(tavolieretemp[i][j])) {
                            System.out.print("|" + "\033[48;5;206m" + "   " + "\033[49m");
                        }
                        if (!giallo.contains(tavolieretemp[i][j])) {
                            if (!arancione.contains(tavolieretemp[i][j])) {
                                if (!rosa.contains(tavolieretemp[i][j])) {
                                    System.out.print("| " + "  ");
                                }
                            }
                        }
                    }
                }
                System.out.print("| " + (i + 1) + " \n");
                if (i != (lato)) {
                    for (int j = 0; j < lato; j++) {
                        System.out.print("|---");
                    }
                    System.out.print("|\n");
                }
            }
        }
    }

    /**
     * Funcione per controllare l'uguaglianza fra i colori di due oggetti pedina.
     * @param col1
     * @param colore2
     * @return
     */
    public boolean confrontacolori(final Colore col1, final String colore2) {
        boolean uguali = false;
        String colore1 = "";
        if (col1 == Colore.rosso) {
            colore1 = "rosso";
        } else {
            if (col1 == Colore.blu) {
                colore1 = "blu";
            }
        }
        if (colore1.equals(colore2)) {
            uguali = true;
        }
        return uguali;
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
     * Funzione che ti permette di abbandonare la partita.
     */
    public void abbandona() {
        int contatore = 0;
        if (partitaInCorso) {
            scelta = areYouSure("Sei sicuro di voler abbandonare la partita?" );
            if (!scelta) {
                System.out.println("Ritorno alla partita in corso...");
            } else {
                System.out.println("Hai abbandonato la partita");
                for (int i = 0; i < (tavolierePartita.getLATO()); i++) {
                    for (int j = 0; j < (tavolierePartita.getLATO()); j++) {
                        if (tavoliere[i][j].isPedinapresente()) {
                            if (!(this.confrontacolori(this.colore, tavoliere[i][j].getPedina().getColore()))) {
                            contatore++;
                            }   
                        }
                    }
                }
                System.out.println("La partita è stata vinta dall'avversario per abbandono con il risultato di: " + contatore + " pedine a 0\n");
                this.tavolierePartita = new Tavoliere();
            }
        } else {
            System.out.println("Nessuna partita in corso");
        }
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
