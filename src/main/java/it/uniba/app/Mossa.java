package it.uniba.app;

import static it.uniba.app.Costanti.INDICEZERO;
import static it.uniba.app.Costanti.INDICEUNO;
import static it.uniba.app.Costanti.INDICEDUE;
import static it.uniba.app.Costanti.INDICETRE;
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
}
