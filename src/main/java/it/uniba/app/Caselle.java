
package it.uniba.app;

public class Caselle {
    private boolean pedina_presente = false ;
    private int riga;
    private char colonna;
    protected Pedina pedina;

    public void setPedina(Pedina pedina) {
        this.pedina = pedina;
    }
   
    public boolean isPedina_presente() {
        return pedina_presente;
    }

    public int getRiga() {
        return riga;
    }

    public char getColonna() {
        return colonna;
    }

    public void setPedina_presente(boolean pedina_presente) {
        this.pedina_presente = pedina_presente;
    }

    public void setRiga(int riga) {
        this.riga = riga;
    }

    public void setColonna(char colonna) {
        this.colonna = colonna;
    }

    public Caselle(int riga, char colonna) {
        this.riga = riga;
        this.colonna = colonna;
    }

}
