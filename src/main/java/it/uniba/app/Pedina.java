
package it.uniba.app;

public class Pedina {
    public enum Colore
    {
        rosso,
        blu
    }
    private Colore colore;

    public Pedina(boolean isRosso) {
        if(isRosso)
            this.colore=Colore.rosso;
        else
            this.colore=Colore.blu;
           
    }
    
    public void setColoreRosso() {
        this.colore = Colore.rosso;
    }
    

    public void setColoreBlu() {
        this.colore = Colore.blu;
    }

    @Override
    public String toString() {
        return "Pedina{" + "colore=" + colore + '}';
    }
    
}
