package it.uniba.app;

/**
 * Classe entity
 * Oggetto Tavoliere, caratterizzato da un tavoliere vero e proprio e un attributo lato.
 */
public class Tavoliere {
    
    private final int lato = 7;
    
    private Caselle[][] tavoliere = new Caselle[lato][lato];

    /**
     * Imposta il valore dell'attributo tavoliere.
     * @param tavoliereinput
     */
    public void setTavoliere(final Caselle[][] tavoliereinput) {
        this.tavoliere = tavoliereinput;
    }
    
    /**
     * Restituisce il valore dell'attributo lato.
     * @return
     */
    public int getLato() {
        return lato;
    }

    /**
     * Restituisce il valore dell'attributo tavoliere.
     * @return 
     */
    public Caselle[][] getTavoliere() {
        return tavoliere;
    }

    /**
     * Visualizza a schermo il tavoliere vuoto con righe e colonne enumerate.
     */
    public void tavoliereVuoto() {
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
                System.out.print("| " + "  ");
            }
            System.out.print("| " + (i+1) + " \n");
            if (i != (lato - 1)) {
                for (int j = 0; j < lato; j++) {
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
        
       char letter = 'a';
       for (int i = 0; i < lato; i++) {
           for (int j = 0; j < lato; j++)
           {
               tavoliere[i][j] = new Caselle((i + 1), letter);
               letter++;
           }
       }
    }
}