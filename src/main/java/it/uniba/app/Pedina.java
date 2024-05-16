
package it.uniba.app;
/**
 * Class entity
 * Classe per rappresentare la pedina.
 */
public class Pedina {
    /**
     * Colore assumibile della pedina.
     */
    public enum Colore {
        /**
         * Il colore di una delle pedine è essere rosso.
         */
        rosso,
        /**
         * Il colore di una delle pedine è essere blu.
         */
        blu
    }
    private Colore colore;

    /**
     *
     * @param isRosso
     */
    public Pedina(final boolean isRosso) {
        if (isRosso) {
            this.colore = Colore.rosso;
        } else {
            this.colore = Colore.blu;
        }
    }
    /**
     * Imposta il colore della pedina a rosso.
     */
    public void setColoreRosso() {
        this.colore = Colore.rosso;
    }
    /**
     * Imposta il colore della pedina a blu.
     */
    public void setColoreBlu() {
        this.colore = Colore.blu;
    }

    /**
     * Restituisce un valore booleano per indicare il colroe della pedina.
     * @return
     */
    public boolean getColoreBoolean() {
        boolean coloreOutput;
        if (colore == Colore.rosso) {
            coloreOutput = true;
        } else {
            coloreOutput = false;
        }
        return coloreOutput;
    }

    /**
     * Visualizzazione della pedina col colore.
     */
    @Override
    public String toString() {
        return "Pedina{" + "colore=" + colore + '}';
    }
}
