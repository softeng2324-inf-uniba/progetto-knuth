package it.uniba.app.Dynamics;

import static it.uniba.app.Main.Costanti.INDICEDUE;
import static it.uniba.app.Main.Costanti.INDICETRE;
import static it.uniba.app.Main.Costanti.INDICEUNO;
import static it.uniba.app.Main.Costanti.INDICEZERO;
import static it.uniba.app.Main.Costanti.INDICESEI;

import it.uniba.app.Components.Tavoliere;
import it.uniba.app.Components.Casella;
import java.util.LinkedHashSet;
import java.util.Set;
/**
 * Classe entity
 * Oggetto Mossa, contenente le due tipologie di mossa effettuabile dal giocatore.
 */
public class Mossa {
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
 * @param tavolierePartita non può essere final poiché viene modificato.
 * @param turnoRosso
 */
public boolean impossibilitadiMovimento(final boolean turnoRosso, Tavoliere tavolierePartita) {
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
        boolean passTurno = false;
            if (arancione.isEmpty() && giallo.isEmpty() && rosa.isEmpty()) {
                passTurno = true;
                } else {
            passTurno = false;
        }
        return passTurno;
    }
}