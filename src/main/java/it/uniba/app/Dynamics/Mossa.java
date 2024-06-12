package it.uniba.app.Dynamics;

import static it.uniba.app.Main.Costanti.INDICEDUE;
import static it.uniba.app.Main.Costanti.INDICETRE;
import static it.uniba.app.Main.Costanti.INDICEUNO;
import static it.uniba.app.Main.Costanti.INDICEZERO;
import static it.uniba.app.Main.Costanti.INDICESEI;

import it.uniba.app.Components.Tavoliere;
import it.uniba.app.Components.Casella;

import java.time.LocalTime;
import java.util.LinkedHashSet;
import java.util.Set;
/**
 * Classe entity
 * Oggetto Mossa, contenente le due tipologie di mossa effettuabile dal giocatore.
 */
public class Mossa {
    private Comandi comando = new Comandi();
    private int contPedineRosso = 0;
    private int contPedineBlu = 0;
    /**
     * Funzione che effettua la mossa di tipo spostamento di una pedina.
     * @param indiciCaselle
     * @param tavolierePartita non può essere final poiché viene modificato.
     * @param turnoRosso
     */
    public void spostamento(final int[] indiciCaselle, Tavoliere tavolierePartita, final boolean turnoRosso) {
        tavolierePartita.getTavoliere()[indiciCaselle[INDICEUNO]][indiciCaselle[INDICEZERO]].setPedinapresente(false);
        tavolierePartita.getTavoliere()[indiciCaselle[INDICEUNO]][indiciCaselle[INDICEZERO]].removePedina();

        tavolierePartita.getTavoliere()[indiciCaselle[INDICETRE]][indiciCaselle[INDICEDUE]].setPedinapresente(true);
        tavolierePartita.getTavoliere()[indiciCaselle[INDICETRE]][indiciCaselle[INDICEDUE]].setPedina(turnoRosso);
    }
    /**
     * Funzione che effettua la mossa di tipo creazione di una nuova pedina.
     * @param indiciCaselle
     * @param tavolierePartita non può essere final poiché viene modificato.
     * @param turnoRosso
     */
    public void creazione(final int[] indiciCaselle, Tavoliere tavolierePartita, final boolean turnoRosso) {
        tavolierePartita.getTavoliere()[indiciCaselle[INDICETRE]][indiciCaselle[INDICEDUE]].setPedinapresente(true);
        tavolierePartita.getTavoliere()[indiciCaselle[INDICETRE]][indiciCaselle[INDICEDUE]].setPedina(turnoRosso);
    }
/**
 * Funzione che ti permette di passare il turno se non puoi svolgere nessuna mossa.
 * @param tavolierePartita
 * @param turnoRosso
 */
public boolean impossibilitadiMovimento(final boolean turnoRosso, final Tavoliere tavolierePartita) {
    Set<Casella> giallo = new LinkedHashSet<>();
    Set<Casella> arancione = new LinkedHashSet<>();
    Set<Casella> rosa = new LinkedHashSet<>();
    int lato = tavolierePartita.getLATO();
    Casella[][] tavolieretemp = tavolierePartita.getTavoliere();
    for (int i = 0; i < lato; i++) {
        for (int j = 0; j < lato; j++) {
            if (tavolierePartita.getTavoliere()[i][j].isPedinapresente()) {
                if ((turnoRosso == tavolieretemp[i][j].getPedina().getColoreBoolean())) {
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
                                            if (!tavolieretemp[m][n].isBlocked()) {
                                                if (!arancione.contains(tavolieretemp[m][n])) {
                                                    if (!rosa.contains(tavolieretemp[m][n])) {
                                                        giallo.add(tavolieretemp[m][n]);
                                                    }
                                                } else {
                                                        arancione.remove(tavolieretemp[m][n]);
                                                        rosa.add(tavolieretemp[m][n]);
                                                }
                                            }
                                        }
                                    } else {
                                        if (Math.abs(m - i) == 2 || Math.abs(n - j) == 2) {
                                            if (!tavolieretemp[m][n].isPedinapresente()) {
                                                if (!tavolieretemp[m][n].isBlocked()) {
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
        }
        boolean passTurno = false;
            if (arancione.isEmpty() && giallo.isEmpty() && rosa.isEmpty()) {
                passTurno = true;
                } else {
            passTurno = false;
        }
        return passTurno;
    }
    /**
     * Restituisce vero se la partita è finita.
     * @return
     */
    public boolean isFinePartita(final Tavoliere tavolierePartita) {
        return (impossibilitadiMovimento(true, tavolierePartita) && impossibilitadiMovimento(false, tavolierePartita));
    }

    /**
     * Funzione per gestire la fine della partita.
     * @param tavolierePartita
     */
    public void partitaFinita(Tavoliere tavolierePartita) {
        contPedineRosso = 0;
        contPedineBlu = 0;
        System.out.println("Tavoliere pieno. La partita è finita.");
        for (int i = 0; i < (tavolierePartita.getLATO()); i++) {
            for (int j = 0; j < (tavolierePartita.getLATO()); j++) {
            if (tavolierePartita.getTavoliere()[i][j].isPedinapresente()) {
                    String colorePedina = tavolierePartita.getTavoliere()[i][j].getPedina().getColore();
                    if (colorePedina.equals("rosso")) {
                        contPedineRosso++;
                    } else {
                        contPedineBlu++;
                    }
                }
            }
        }
        System.out.println("Il risultato è di: " + contPedineRosso + " pedine a " + contPedineBlu);
        if (contPedineRosso > contPedineBlu) {
            System.out.println("Vince il giocatore con le pedine rosse!");
        } else {
            if (contPedineRosso < contPedineBlu) {
                System.out.println("Vince il giocatore con le pedine blu!");
            } else {
                System.out.println("Parità!");
            }
        }
        tavolierePartita.pulisciTavoliere();
        comando.setOrarioRichiesta(LocalTime.now());
    }
    /**
     * Funzione che restituisce il valore dell'attributo contPedineRosso.
     * @return
     */
    public int getContPedineRosso() {
        return contPedineRosso;
    }
    /**
     * Funzione che restituisce il valore dell'attributo contPedineBlu.
     * @return
     */
    public int getContPedineBlu() {
        return contPedineBlu;
    }
}
