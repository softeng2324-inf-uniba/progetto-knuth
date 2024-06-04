
package it.uniba.app.Components;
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
     * Restituisce il colore della pedina sotto forma di stringa.
     * @return
     */
    public String getColore() {
        String coloreoutput = "";
        if (colore == Colore.rosso) {
            coloreoutput = "rosso";
        } else {
            if (colore == Colore.blu) {
            coloreoutput = "blu";
            }
        }
        return coloreoutput;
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
     * Visualizzazione della pedina in base al colore.
     */
    @Override
    public String toString() {
        if (this.colore == Colore.rosso) {
            return "🔴 ";
        } else {
            return "🔵 ";
        }
    }
}
