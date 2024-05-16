package it.uniba.app;

/**
 * Classe entity
 * Oggetto Tavoliere, caratterizzato da un tavoliere vero e proprio e un attributo lato.
 */
public class Tavoliere {

    private static final int LATO = 7;

    private Caselle[][] tavoliere = new Caselle[LATO][LATO];

    /**
     * Imposta il valore dell'attributo tavoliere.
     * @param tavoliereinput
     */
    public void setTavoliere(final Caselle[][] tavoliereinput) {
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
    public Caselle[][] getTavoliere() {
        Caselle[][] tavolieretemp = new Caselle[LATO][LATO];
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
            if (i != (LATO - 1)) {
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
                tavoliere[i][j] = new Caselle((i + 1), letter);
                letter++;
            }
        }
    }

    /**
     * Costrutto dell'oggetto Tavoliere con una data matrice.
     * @param tavoliereinput
     */
    public Tavoliere(final Caselle[][] tavoliereinput) {
        for (int i = 0; i < LATO; i++) {
            for (int j = 0; j < LATO; j++) {
                tavoliere[i][j] = tavoliereinput[i][j];
            }
        }
    }
}
