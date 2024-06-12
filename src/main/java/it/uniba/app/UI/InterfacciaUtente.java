package it.uniba.app.UI;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import it.uniba.app.Components.Casella;
import it.uniba.app.Components.Tavoliere;
import it.uniba.app.Dynamics.ListaComandi;
import it.uniba.app.Dynamics.Mossa;

import static it.uniba.app.Main.InsiemeCostanti.INDICEZERO;
import static it.uniba.app.Main.InsiemeCostanti.INDICEUNO;
import static it.uniba.app.Main.InsiemeCostanti.INDICEDUE;
import static it.uniba.app.Main.InsiemeCostanti.INDICETRE;
import static it.uniba.app.Main.InsiemeCostanti.INDICEQUATTRO;
import static it.uniba.app.Main.InsiemeCostanti.INDICECINQUE;
import static it.uniba.app.Main.InsiemeCostanti.INDICESEI;
import static it.uniba.app.Main.InsiemeCostanti.INDICEMENOUNO;

/**
 * Class boundary
 * Classe per l'implementazione della interfaccia utente.
 */
public final class InterfacciaUtente {
    private String s; // comando scritto da linea di comando
    private final String regComando;
    private final String regFlag;
    private final String regMossa;
    private final ListaComandi comando = new ListaComandi();
    private Tavoliere tavolierePartita = new Tavoliere();
    private Mossa mossa = new Mossa();
    private boolean turnoRosso = true;
    private static final InterfacciaUtente INSTANCE = new InterfacciaUtente();
    private List<String> cronMosse = new ArrayList<>();

    /**
     * Definizione delle strutture di comando e di flag.
     */
    private InterfacciaUtente() {
        this.regFlag = "[-]{1,2}[a-zA-Z]+";
        this.regComando = "[/]{1}[a-zA-Z]+ ?([a-g][1-7]){0,1}";
        this.regMossa = "[a-g][1-7][-][a-g][1-7]";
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
     * Funzione per veficare che la stringa abbia la struttura di una mossa.
     * @param str
     * @return
     */
    public boolean isAMove(final String str) {
        boolean match = str.matches(regMossa);
        return match;
    }

    /**
     * Funzione che rimanda ad ogni comando in base alla stringa scritta
     * dall'utente.
     */
    public void executeCommands(final Scanner scan) {
        if (!mossa.isFinePartita(tavolierePartita) || !comando.isPartitaInCorso()) {
            if (!mossa.impossibilitadiMovimento(turnoRosso, tavolierePartita) || !comando.isPartitaInCorso()) {
                System.out.print("Scrivere comando, flag o fare una mossa[del tipo a1-a2] : ");
                this.s = scan.nextLine();
                String casBlocca = null;
                String[] stringTokens = s.split("\\s");
                s = stringTokens[0];
                if (stringTokens.length == 2) {
                    casBlocca = stringTokens[1];
                    Pattern pattern = Pattern.compile("([a-g][1-7])?");
                    Matcher matcher = pattern.matcher(casBlocca);
                    boolean matchFound = matcher.matches();
                    if (matchFound) {
                        casBlocca = stringTokens[1];
                    } else {
                        casBlocca = null;
                    }
                }

                if (isACommand(s)) {
                    switch (s) {
                        case "/help":
                            comando.help();
                            break;
                        case "/gioca":
                            boolean wasPartitaInCorso;
                            wasPartitaInCorso = comando.isPartitaInCorso();
                            comando.gioca(tavolierePartita);
                            if (!wasPartitaInCorso) {
                                cronMosse.clear();
                                System.out.println("Inizia il rosso.");
                                comando.tavoliereAttuale(tavolierePartita);
                            }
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
                        case "/mosse":
                            boolean partitaInCorso = comando.isPartitaInCorso();
                            comando.cronologiaMosse(cronMosse, partitaInCorso);
                            break;
                        case "/tempo":
                            comando.tempoTrascorso();
                            break;
                        case "/blocca":
                            comando.blocca(casBlocca, tavolierePartita, cronMosse);
                            comando.tavoliereAttuale(tavolierePartita);
                            break;
                        case "/abbandona":
                            comando.abbandona(tavolierePartita, turnoRosso, scan);
                            turnoRosso = true;
                            break;
                        case "/esci":
                            String siNo = comando.esci(scan);
                            if (siNo.equals("si")) {
                                Runtime.getRuntime().halt(0);
                            }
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
                    } else if (isAMove(s)) {
                        if (comando.isPartitaInCorso()) {
                            int s0 = convertLettertoNumber(s.charAt(INDICEZERO));
                            int s1 = Character.getNumericValue(s.charAt(INDICEUNO)) - INDICEUNO;
                            int s3 = convertLettertoNumber(s.charAt(INDICETRE));
                            int s4 = Character.getNumericValue(s.charAt(INDICEQUATTRO)) - INDICEUNO;
                            Casella casPart = tavolierePartita.getTavoliere()[s1][s0];
                            Casella casArrivo = tavolierePartita.getTavoliere()[s4][s3];
                            if (casPart.isPedinapresente() && casPart.getPedina().getColoreBoolean() == turnoRosso) {
                                if (!casArrivo.isPedinapresente()) {
                                    if (!casArrivo.isBlocked()) {
                                        int[] indiciCaselle = {s0, s1, s3, s4};
                                        int difcol = Math.abs(s0 - s3);
                                        int difriga = Math.abs(s1 - s4);
                                        if ((difriga == 1 && difcol < 2) || (difcol == 1 && difriga < 2)) {
                                            mossa.creazione(indiciCaselle, tavolierePartita, turnoRosso);
                                            comando.cattura(tavolierePartita, turnoRosso, indiciCaselle);
                                            comando.tavoliereAttuale(tavolierePartita);
                                            String mossTurno = "";
                                            mossTurno = phraseColorful(turnoRosso) + "(" + isTurnoRosso() + ") " + s;
                                            mossTurno = mossTurno + "\033[39m";
                                            cronMosse.add(mossTurno);
                                            turnoRosso = !turnoRosso;
                                        } else {
                                            if ((difriga == 2 && difcol <= 2) || (difcol == 2 && difriga <= 2)) {
                                                mossa.spostamento(indiciCaselle, tavolierePartita, turnoRosso);
                                                comando.cattura(tavolierePartita, turnoRosso, indiciCaselle);
                                                comando.tavoliereAttuale(tavolierePartita);
                                                String mossTurn = "";
                                                mossTurn = phraseColorful(turnoRosso) + "(" + isTurnoRosso() + ") " + s;
                                                mossTurn = mossTurn + "\033[39m";
                                                cronMosse.add(mossTurn);
                                                turnoRosso = !turnoRosso;
                                            } else {
                                                System.out.println("Mossa non valida : caselle non compatibili.");
                                            }
                                        }
                                    } else {
                                        System.out.println("Caselle non accessibili in questo tavoliere.");
                                        }
                                } else {
                                    System.out.println("La casella d'arrivo non è valida. Scegli una casella vuota.");
                                }
                            } else {
                                System.out.println("Casella di partenza non valida. Scegli una pedina del tuo colore.");
                            }
                    } else {
                        System.out.println("La partita non è ancora iniziata. Usa il comando /gioca per iniziarla.");
                    }
                } else {
                    System.out.println("Formato comando/flag non valido (/, - o -- seguito da parola chiave)");
                }
            }
        } else {
            turnoRosso = !turnoRosso;
            System.out.println("Non hai a disposizione alcuna mossa. Il turno passa a " + isTurnoRosso());
        }
    } else {
            mossa.partitaFinita(tavolierePartita);
            comando.setPartitaInCorso(false);
            turnoRosso = true;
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

    /**
     * Funzione per colorare la frase nella cronologia mosse.
     * @param turnRosso
     * @return
     */
    public String phraseColorful(final boolean turnRosso) {
        String codice;
        if (turnRosso) {
            codice = "\033[38;5;196m";
        } else {
            codice = "\033[38;5;27m";
        }
        return codice;
    }

    /**
     * Funzione che converte una lettera in un numero in base alla sua posizione
     * nell'alfabeto.
     * @param indice
     * @return
     */
    public int convertLettertoNumber(final char indice) {
        int i;
        switch (indice) {
            case 'a':
                i = INDICEZERO;
                break;
            case 'b':
                i = INDICEUNO;
                break;
            case 'c':
                i = INDICEDUE;
                break;
            case 'd':
                i = INDICETRE;
                break;
            case 'e':
                i = INDICEQUATTRO;
                break;
            case 'f':
                i = INDICECINQUE;
                break;
            case 'g':
                i = INDICESEI;
                break;
            default:
                i = INDICEMENOUNO;
                break;
        }
        return i;
    }
}
