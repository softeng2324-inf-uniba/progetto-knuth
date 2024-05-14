
package it.uniba.app;
/**
 * Classe per rappresentare la pedina.
 */
public class Pedina {

    /**
     * Colore assumibile della pedina.
     */
    public enum Colore {
        /**
         * Il colore di una delle pedine può essere rosso.
         */
        rosso,
        /**
         * Il colore di una delle pedine può essere blu.
         */
        blu
    }
    private Colore colore;

    /**
     *
     * @param isRosso
     */
    public Pedina(boolean isRosso) {
        if (isRosso)
        {
            this.colore = Colore.rosso;
        }
        else
        {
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
     * Visualizzazione della pedina col colore.
     */
    @Override
    public String toString() {
        return "Pedina{" + "colore=" + colore + '}';
    }
}
