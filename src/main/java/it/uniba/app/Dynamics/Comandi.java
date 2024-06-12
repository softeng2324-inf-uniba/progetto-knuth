package it.uniba.app.Dynamics;

import static it.uniba.app.Main.Costanti.INDICECINQUE;
import static it.uniba.app.Main.Costanti.INDICEDUE;
import static it.uniba.app.Main.Costanti.INDICENOVE;
import static it.uniba.app.Main.Costanti.INDICETRE;
import static it.uniba.app.Main.Costanti.INDICEQUATTRO;
import static it.uniba.app.Main.Costanti.INDICESEI;
import static it.uniba.app.Main.Costanti.INDICEUNO;
import static it.uniba.app.Main.Costanti.INDICEZERO;

import java.util.LinkedHashSet;
import java.util.Set;
import it.uniba.app.Components.Casella;
import it.uniba.app.Components.Tavoliere;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;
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
    private boolean partitaInCorso;
    private boolean scelta;
    private Set<String> yesAlias;
    private Set<String> noAlias;
    private String s;
    private LocalTime orarioInizio;
    private LocalTime orarioRichiesta;
    private boolean inb1 = false;
    private boolean inb2 = false;
    private int conta = 0;
    /**
     * Funzione per impostare la variabile che indica se la partita è in corso oppure no.
     * @param isPartitaInCorso
     */
    public void setPartitaInCorso(final boolean isPartitaInCorso) {
        this.partitaInCorso = isPartitaInCorso;
    }
    /**
     * Funzione per stabilire di che colore è il turno.
     * @param turnoRosso
     * @return
     */
    public Colore isMyTurn(final boolean turnoRosso) {
        Colore color;
        if (turnoRosso) {
            color = Colore.rosso;
        } else {
            color = Colore.blu;
        }
        return color;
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
        System.out.println("/mosse: il comando mostra la storia delle mosse effettuate.");
        System.out.println("/tempo: il comando mostra il tempo trascorso dall'inzio partita.");
        System.out.println("/blocca xn: il comando mostra le caselle non accessibili.Non e' possibile:");
        System.out.println("\t     1. bloccare le caselle di partenza;");
        System.out.println("\t     2. bloccare le caselle adiacenti a quelle di partenza;");
        System.out.println("\t     3. bloccare le caselle a distanza 2 da quelle di partenza.");
      }
    /**
     * Funzioni per il comando /gioca.
     * @param tavolierePartita non può essere final in quanto deve essere modificato.
     */
    public void gioca(Tavoliere tavolierePartita) {
        boolean isRosso = true;
        if (partitaInCorso) {
            System.out.println("Una partita e' gia' in corso, impossibile avviarne una nuova");
        } else {
            orarioInizio = LocalTime.now();
            partitaInCorso = true;
            Casella[][] tavoliere = tavolierePartita.getTavoliere();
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
     * @param tavolierePartita
     */
    public void tavoliereAttuale(final Tavoliere tavolierePartita) {
        if (partitaInCorso) {
            char letter = 'a';
            for (int j = 0; j < tavolierePartita.getLATO(); j++) {
                System.out.print("  " + (letter) + " ");
                letter++;
            }
            System.out.print("\n");

            for (int j = 0; j < tavolierePartita.getLATO(); j++) {
                System.out.print("|---");
            }
            System.out.print("|\n");

             for (int i = 0; i < tavolierePartita.getLATO(); i++) {
                for (int j = 0; j < tavolierePartita.getLATO(); j++) {
                            if (!tavolierePartita.getTavoliere()[i][j].isPedinapresente()) {
                                if (tavolierePartita.getTavoliere()[i][j].isBlocked()) {
                                    System.out.print("|" + "\033[48;5;243m" + "   " + "\033[49m");
                                } else {
                                    System.out.print("| " + "  ");
                                }
                            } else {
                                System.out.print("|" + tavolierePartita.getTavoliere()[i][j].getPedina().toString());
                            }
                        }
                System.out.print("| " + (i + 1) + " \n");
                if (i != (tavolierePartita.getLATO())) {
                      for (int j = 0; j < tavolierePartita.getLATO(); j++) {
                          System.out.print("|---");
                      }
                      System.out.print("|\n");
                }
            }
        } else {
            System.out.println("Nessuna partita in corso. Per iniziare una nuova partita utilizza il comando /gioca ");
        }
    }
    /**
     * Funzioni per la visualizzione delle mosse possibili per l'utente (/qualimosse).
     * @param tavolierePartita
     * @param turnoRosso
     */
    public void qualimosse(final Tavoliere tavolierePartita, final boolean turnoRosso) {
        Colore colore = isMyTurn(turnoRosso);
        if (!this.partitaInCorso) {
            System.out.println("Non c'è alcuna partita in corso. Iniziane una digitando il comando /gioca.");
        } else {
            Set<Casella> giallo = new LinkedHashSet<>();
            Set<Casella> arancione = new LinkedHashSet<>();
            Set<Casella> rosa = new LinkedHashSet<>();
            int lato = tavolierePartita.getLATO();
            Casella[][] tavolieretemp = tavolierePartita.getTavoliere();
            for (int i = 0; i < lato; i++) {
                for (int j = 0; j < lato; j++) {
                    if (tavolierePartita.getTavoliere()[i][j].isPedinapresente()) {
                        if (confrontacolori(colore, tavolieretemp[i][j].getPedina().getColore())) {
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
                                                if (!rosa.contains(tavolieretemp[m][n])) {
                                                    giallo.add(tavolieretemp[m][n]);
                                                }
                                            } else {
                                                    arancione.remove(tavolieretemp[m][n]);
                                                    rosa.add(tavolieretemp[m][n]);
                                            }
                                        }
                                    } else {
                                        if (Math.abs(m - i) == 2 || Math.abs(n - j) == 2) {
                                            if (!tavolieretemp[m][n].isPedinapresente()) {
                                                if (!giallo.contains(tavolieretemp[m][n])) {
                                                    if (!rosa.contains(tavolieretemp[m][n])) {
                                                        arancione.add(tavolieretemp[m][n]);
                                                    }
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
                        if (tavolieretemp[i][j].isBlocked()) {
                            System.out.print("|" + "\033[48;5;243m" + "   " + "\033[49m");
                        } else {
                            if (giallo.contains(tavolieretemp[i][j])) {
                                System.out.print("|" + "\033[48;5;226m" + "   " + "\033[49m");
                            } else {
                                if (arancione.contains(tavolieretemp[i][j])) {
                                    System.out.print("|" + "\033[48;5;208m" + "   " + "\033[49m");
                                } else {
                                    if (rosa.contains(tavolieretemp[i][j])) {
                                        System.out.print("|" + "\033[48;5;206m" + "   " + "\033[49m");
                                    } else {
                                        System.out.print("| " + "  ");
                                    }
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
     * Funzione per controllare l'uguaglianza fra i colori di due oggetti pedina.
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

    //Funzioni per il comando /blocca
    /**
     * Funzione che esegue il comando /blocca, rendendo inusabile una casella del tabellone.
     * @param casella
     * @param tavolierePartita non può essere final in quanto deve essere modificato.
     * @param cronMosse
     */
    public void blocca(final String casella, Tavoliere tavolierePartita, final List<String> cronMosse) {
        inb1 = false;
        inb2 = false;
        if (isPartitaInCorso()) {
            if (cronMosse.isEmpty()) {
                String vuota = null;
                if (casella != vuota) {
                    int i = rigaDaBloccare(casella);
                    int j = colonnaDaBloccare(casella);
                    Casella casellaDaBloccare = tavolierePartita.getTavoliere()[i][j];
                    if (!casellaDaBloccare.isPedinapresente()) {
                        if (casellaDaBloccare.isBlocked()) {
                            System.out.println("Casella già bloccata.");
                        } else {
                            if (tavolierePartita.getCaselleBloccate() >= INDICENOVE) {
                                System.out.println("E' possibile bloccare un massimo di 9 caselle per partita.");
                            } else {
                                Set<Casella> blacklist1 = tavolierePartita.getBlacklist1();
                                Set<Casella> blacklist2 = tavolierePartita.getBlacklist2();
                                if (!blacklist1.contains(casellaDaBloccare)) {
                                    if (!blacklist2.contains(casellaDaBloccare)) {
                                        casellaDaBloccare.setBlocked(true);
                                        tavolierePartita.setCaselleBloccate(tavolierePartita.getCaselleBloccate() + 1);
                                    }
                                }
                                    if (blacklist1.contains(casellaDaBloccare)) {
                                        casellaInBlacklist1(casellaDaBloccare, tavolierePartita);
                                    }
                                    if (blacklist2.contains(casellaDaBloccare)) {
                                        casellainBlacklist2(casellaDaBloccare, tavolierePartita);
                                    }
                                }
                            }
                    } else {
                        System.out.println("Non è possibile bloccare una casella piena.");
                    }
                } else {
                    System.out.println("Non è stata indicata alcuna casella da bloccare.");
                }
            } else {
                System.out.println("Non puoi bloccare una casella a partita già iniziata!");
            }
        } else {
            System.out.println("Digita il comando /gioca prima di personalizzare il tuo tavoliere!");
        }
    }

    /**
     * Fuznione per bloccare una casella adiaccente a una pedina iniziale a distanza 1.
     * @param casellaDaBloccare
     * @param tavolierePartita non può essere final in quanto deve essere modificato.
     */
    public void casellaInBlacklist1(final Casella casellaDaBloccare, Tavoliere tavolierePartita) {
        inb1 = true;
        Set<Casella> blacklist1a1 = tavolierePartita.getBlacklist1a1();
        Set<Casella> blacklist1a7 = tavolierePartita.getBlacklist1a7();
        Set<Casella> blacklist1g1 = tavolierePartita.getBlacklist1g1();
        Set<Casella> blacklist1g7 = tavolierePartita.getBlacklist1g7();
        if (blacklist1a1.contains(casellaDaBloccare)) {
            conta = 0;
            for (Casella c : blacklist1a1) {
                if (c.isBlocked()) {
                    conta++;
                }
            }
            if (conta >= 2) {
                System.out.println("Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 1.");
            } else {
                casellaDaBloccare.setBlocked(true);
                tavolierePartita.setCaselleBloccate(tavolierePartita.getCaselleBloccate() + 1);
            }
        } else {
            if (blacklist1a7.contains(casellaDaBloccare)) {
                conta = 0;
                for (Casella c : blacklist1a7) {
                    if (c.isBlocked()) {
                        conta++;
                    }
                }
                if (conta >= 2) {
                    System.out
                            .println("Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 1.");
                } else {
                    casellaDaBloccare.setBlocked(true);
                    tavolierePartita.setCaselleBloccate(tavolierePartita.getCaselleBloccate() + 1);
                }
            } else {
                if (blacklist1g1.contains(casellaDaBloccare)) {
                    conta = 0;
                    for (Casella c : blacklist1g1) {
                        if (c.isBlocked()) {
                            conta++;
                        }
                    }
                    if (conta >= 2) {
                        System.out.println(
                                "Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 1.");
                    } else {
                        casellaDaBloccare.setBlocked(true);
                        tavolierePartita.setCaselleBloccate(tavolierePartita.getCaselleBloccate() + 1);
                    }
                } else {
                    if (blacklist1g7.contains(casellaDaBloccare)) {
                        conta = 0;
                        for (Casella c : blacklist1g7) {
                            if (c.isBlocked()) {
                                conta++;
                            }
                        }
                        if (conta >= 2) {
                            System.out.println(
                                    "Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 1.");
                        } else {
                            casellaDaBloccare.setBlocked(true);
                            tavolierePartita.setCaselleBloccate(tavolierePartita.getCaselleBloccate() + 1);
                        }
                    }
                }
            }
        }
    }
    /**
     * Funzione che restituisce il valore di Inb1.
     * @return
     */
    public boolean isInb1() {
        return inb1;
    }
    /**
     * Funzione che restituisce il valore di Inb2.
     * @return
     */
    public boolean isInb2() {
        return inb2;
    }
    /**
     * Funzione per bloccare una casella adiacente a una pedina a distanza 2.
     * @param casellaDaBloccare
     * @param tavolierePartita non può essere final in quanto deve essere modificato.
     */
    public void casellainBlacklist2(final Casella casellaDaBloccare, Tavoliere tavolierePartita) {
        inb2 = true;
        Set<Casella> blacklist2a1 = tavolierePartita.getBlacklist2a1();
        Set<Casella> blacklist2a7 = tavolierePartita.getBlacklist2a7();
        Set<Casella> blacklist2g1 = tavolierePartita.getBlacklist2g1();
        Set<Casella> blacklist2g7 = tavolierePartita.getBlacklist2g7();
        if (blacklist2a1.contains(casellaDaBloccare)) {
            conta = 0;
            for (Casella c : blacklist2a1) {
                if (c.isBlocked()) {
                    conta++;
                }
            }
            if (conta >= INDICEQUATTRO) {
                System.out.println("Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 2.");
            } else {
                casellaDaBloccare.setBlocked(true);
                tavolierePartita.setCaselleBloccate(tavolierePartita.getCaselleBloccate() + 1);
            }
        } else {
            if (blacklist2a7.contains(casellaDaBloccare)) {
                conta = 0;
                for (Casella c : blacklist2a7) {
                    if (c.isBlocked()) {
                        conta++;
                    }
                }
                if (conta >= INDICEQUATTRO) {
                    System.out
                            .println("Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 2.");
                } else {
                    casellaDaBloccare.setBlocked(true);
                    tavolierePartita.setCaselleBloccate(tavolierePartita.getCaselleBloccate() + 1);
                }
            } else {
                if (blacklist2g1.contains(casellaDaBloccare)) {
                    conta = 0;
                    for (Casella c : blacklist2g1) {
                        if (c.isBlocked()) {
                            conta++;
                        }
                    }
                    if (conta >= INDICEQUATTRO) {
                        System.out.println(
                                "Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 2.");
                    } else {
                        casellaDaBloccare.setBlocked(true);
                        tavolierePartita.setCaselleBloccate(tavolierePartita.getCaselleBloccate() + 1);
                    }
                } else {
                    if (blacklist2g7.contains(casellaDaBloccare)) {
                        conta = 0;
                        for (Casella c : blacklist2g7) {
                            if (c.isBlocked()) {
                                conta++;
                            }
                        }
                        if (conta >= INDICEQUATTRO) {
                            System.out.println(
                                    "Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 2.");
                        } else {
                            casellaDaBloccare.setBlocked(true);
                            tavolierePartita.setCaselleBloccate(tavolierePartita.getCaselleBloccate() + 1);
                        }
                    }
                }
            }
        }
    }

    /**
     * Funzione che restituisce il valore numerico dell'indice colonna di una casella.
     * @param casella
     * @return
     */
    public int colonnaDaBloccare(final String casella) {
        int c = -1;
        switch (casella.charAt(INDICEZERO)) {
            case 'a':
                c = INDICEZERO;
            break;
            case 'b':
                c = INDICEUNO;
            break;
            case 'c':
                c = INDICEDUE;
            break;
            case 'd':
                c = INDICETRE;
            break;
            case 'e':
                c = INDICEQUATTRO;
            break;
            case 'f':
                c = INDICECINQUE;
            break;
            case 'g':
                c = INDICESEI;
            break;
            default:
                c = -1;
            break;
        }
        return c;
    }

    /**
     * Funzione che restituisce il valore numerico dell'indice riga di una colonna.
     * @param casella
     * @return
     */
    public int rigaDaBloccare(final String casella) {
        int r = Character.getNumericValue(casella.charAt(INDICEUNO)) - 1;
        return r;
    }

    // Funzioni per il comando /esci.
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
     * @param scan
     * @return
     */
    public boolean areYouSure(final String stringaDaLeggere, final Scanner scan) {
        yesAlias = setYesAlias();
        noAlias = setNoAlias();
        System.out.print(stringaDaLeggere);
        this.s = scan.nextLine();
        scelta = yesAlias.contains(s);
        if (!scelta) {
            scelta = !(noAlias.contains(s));
        }
        return scelta;
    }
    /**
     * Funzione che ti permette di abbandonare la partita.
     * @param tavolierePartita non può essere final in quanto deve essere modificato.
     * @param turnoRosso
     * @param scan
     */
    public void abbandona(Tavoliere tavolierePartita, final boolean turnoRosso, final Scanner scan) {
        Colore colore = isMyTurn(turnoRosso);
        int contatore = 0;
        if (partitaInCorso) {
            scelta = areYouSure("Giocatore " + turnoColor(turnoRosso) + ", vuoi abbandonare la partita? ", scan);
            if (!scelta) {
                System.out.println("Ritorno alla partita in corso...");
            } else {
                orarioRichiesta = LocalTime.now();
                partitaInCorso = false;
                System.out.println("Hai abbandonato la partita");
                for (int i = 0; i < (tavolierePartita.getLATO()); i++) {
                    for (int j = 0; j < (tavolierePartita.getLATO()); j++) {
                        if (tavolierePartita.getTavoliere()[i][j].isPedinapresente()) {
                            String colorePedina = tavolierePartita.getTavoliere()[i][j].getPedina().getColore();
                            if (!(this.confrontacolori(colore, colorePedina))) {
                            contatore++;
                            }
                        }
                    }
                }
                System.out.println("L'avversario vince la partita per abbandono.\n");
                System.out.println("Il risultato è di: " + contatore + " pedine a 0.\n");
                tavolierePartita.pulisciTavoliere();
            }
        } else {
            System.out.println("Nessuna partita in corso");
        }
    }
    /**
     * Funzione per uscire dal gioco.
     * * @param scan
     */
    public String esci(final Scanner scan) {
        scelta = areYouSure("Sei sicuro di chiudere il gioco? ", scan);
        if (!scelta)  {
            System.out.println("Ritorno alla partita in corso...");
            return "no";
        } else {
            System.out.println("Chiusura della partita in corso...");
            return "si";
        }
    }
    /**
     * Funzione che conteggia il tempo trascorso dall'inizio della partita.
     */
    public void tempoTrascorso() {
        if (!isPartitaInCorso()) {
            System.out.println("Non e' possibile visionare il tempo perche' non e' in corso nessuna partita");
        } else {
            orarioRichiesta = LocalTime.now();
            int contaTempo = orarioRichiesta.toSecondOfDay() - orarioInizio.toSecondOfDay();
            System.out.println("Tempo trascorso dall'inizio della partita e'" + LocalTime.ofSecondOfDay(contaTempo));
        }
    }
    /**
     * Funzione per impostare il valore di OrarioRichiesta.
     * @param orarioRichiesto
     */
    public void setOrarioRichiesta(final LocalTime orarioRichiesto) {
        this.orarioRichiesta = orarioRichiesto;
    }

    /**
     * Funzione che visualizza la cronologia delle mosse.
     * @param mosse
     * @param partitaCorso
     */
    public void cronologiaMosse(final List<String> mosse, final boolean partitaCorso) {
        if (partitaCorso) {
            if (mosse.isEmpty()) {
                System.out.println("Non è stata fatta alcuna mossa.");
            } else {
                for (String m : mosse) {
                    System.out.println(m);
                }
            }
        } else {
            System.out.println("Non puoi visualizzare la cronologia delle mosse senza una partita in corso.");
        }
    }

    /**
     * Funzione che visualizza la stringa rosso o blu in base al giocatore.
     * @param turnoRosso
     * @return
     */
    public String turnoColor(final boolean turnoRosso) {
        String colore;
        if (turnoRosso) {
            colore = "rosso";
        } else {
            colore = "blu";
        }
        return colore;
    }

    /**
     * Funzione per restituire la variabile che indica se la partita è in corso.
     * @return
     */
    public boolean isPartitaInCorso() {
        return partitaInCorso;
    }
    /**
     * Funzione per restituire l'orario di inizio partita.
     * @return
     */
    public LocalTime getOrarioInizio() {
        return orarioInizio;
    }
    /**
     * Funzione che gestisce la cattura delle pedina alla fine di ogni turno.
     * @param tavolierePartita non può essere final in quanto deve essere modificato.
     * @param turnoRosso
     */
    public void cattura(Tavoliere tavolierePartita, final boolean turnoRosso, final int[] indiciCaselle) {
        Colore colore = isMyTurn(turnoRosso);
        int iInf;
        int iSup;
        int jInf;
        int jSup;
        int i = indiciCaselle[INDICETRE];
        int j = indiciCaselle[INDICEDUE];
        if (i - 1 >= INDICEZERO) {
            iInf = i - 1;
        } else {
            iInf = 0;
        }
        if (i + 1 <= INDICESEI) {
            iSup = i + 2;
        } else {
            iSup = INDICESEI + 1;
        }
        if (j - 1 >= INDICEZERO) {
            jInf = j - 1;
        } else {
            jInf = INDICEZERO;
        }
        if (j + 1 <= INDICESEI) {
            jSup = j + 2;
        } else {
            jSup = INDICESEI + 1;
        }
        for (int m = iInf; m < iSup; m++) {
                for (int n = jInf; n < jSup; n++) {
                    if (tavolierePartita.getTavoliere()[m][n].isPedinapresente()) {
                            String colorePedina = tavolierePartita.getTavoliere()[m][n].getPedina().getColore();
                            if (!(this.confrontacolori(colore, colorePedina))) {
                                tavolierePartita.getTavoliere()[m][n].removePedina();
                                tavolierePartita.getTavoliere()[m][n].setPedina(turnoRosso);
                            }
                        }
                }
        }
    }

}
