package it.uniba.app.Components;

/**
 * Classe entity
 * Oggetto Tavoliere, caratterizzato da un tavoliere vero e proprio e un attributo lato.
 */
public class Tavoliere {

    private static final int LATO = 7;

    private Casella[][] tavoliere = new Casella[LATO][LATO];

    /**
     * Imposta il valore dell'attributo tavoliere.
     * @param tavoliereinput
     */
    public void setTavoliere(final Casella[][] tavoliereinput) {
        this.tavoliere = new Tavoliere(tavoliereinput).tavoliere;
    }

    /**
     * Restituisce il valore dell'attributo lato.
     * @return
     */
    public int getLATO() {
        return LATO;
    }

    /**
     * Restituisce il valore dell'attributo tavoliere.
     * @return
     */
    public Casella[][] getTavoliere() {
        Casella[][] tavolieretemp = new Casella[LATO][LATO];
        for (int i = 0; i < LATO; i++) {
            tavolieretemp[i] = tavoliere[i];
        }
        return tavolieretemp;
    }

    /**
     * Visualizza a schermo il tavoliere vuoto con righe e colonne enumerate.
     */
    public void tavoliereVuoto() {
        char letter = 'a';

        for (int j = 0; j < LATO; j++) {
            System.out.print("  " + (letter) + " ");
            letter++;
        }
        System.out.print("\n");

        for (int j = 0; j < LATO; j++) {
            System.out.print("|---");
        }
        System.out.print("|\n");

        for (int i = 0; i < LATO; i++) {
            for (int j = 0; j < LATO; j++) {
                System.out.print("| " + "  ");
            }
            System.out.print("| " + (i + 1) + " \n");
            if (i != (LATO)) {
                for (int j = 0; j < LATO; j++) {
                    System.out.print("|---");
                }
                System.out.print("|\n");
            }
        }
    }

    /**
     * Costruttore dell'oggetto Tavoliere.
     */
    public Tavoliere() {
        for (int i = 0; i < LATO; i++) {
            char letter = 'a';
            for (int j = 0; j < LATO; j++) {
                tavoliere[i][j] = new Casella((i + 1), letter);
                letter++;
            }
        }
    }

    /**
     * Costrutto dell'oggetto Tavoliere con una data matrice.
     * @param tavoliereinput
     */
    public Tavoliere(final Casella[][] tavoliereinput) {
        for (int i = 0; i < LATO; i++) {
            for (int j = 0; j < LATO; j++) {
                tavoliere[i][j] = tavoliereinput[i][j];
            }
        }
    }
}
