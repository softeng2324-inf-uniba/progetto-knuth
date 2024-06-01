package it.uniba.app;
/**
 * Classe entity
 * Oggetto Mossa, contenente le due tipologie di mossa effettuabile dal giocatore.
 */
public class Mossa {
    static final int INDICEZERO = 0;
    static final int INDICEUNO = 1;
    static final int INDICEDUE = 2;
    static final int INDICETRE = 3;
    /**
     * Funzione che effettua la mossa di tipo spostamento.
     * @param indiciCaselle
     * @param tavolierePartita non può essere final poichè viene modificato.
     * @param turnoRosso
     */
    public void spostamento(final int[] indiciCaselle, Tavoliere tavolierePartita, final boolean turnoRosso) {
        tavolierePartita.getTavoliere()[indiciCaselle[INDICEUNO]][indiciCaselle[INDICEZERO]].setPedinapresente(false);
        tavolierePartita.getTavoliere()[indiciCaselle[INDICEUNO]][indiciCaselle[INDICEZERO]].removePedina();

        tavolierePartita.getTavoliere()[indiciCaselle[INDICETRE]][indiciCaselle[INDICEDUE]].setPedinapresente(true);
        tavolierePartita.getTavoliere()[indiciCaselle[INDICETRE]][indiciCaselle[INDICEDUE]].setPedina(turnoRosso);
    }
}
