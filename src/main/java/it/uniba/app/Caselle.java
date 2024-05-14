package it.uniba.app;
/**
 * Oggetto Caselle, caratterizzato da indice di riga e di colonna e da una pedina, che può essere presente o meno.
 */
public class Caselle {
    private boolean pedinapresente = false;
    private int riga;
    private char colonna;
    private Pedina pedina;

    public Pedina getPedina() {
        return pedina;
    }
    
    public void setPedina(final Pedina pedinainput) {
        this.pedina = pedinainput;
    }
    
    public boolean isPedinapresente() {
        return pedinapresente;
    }
    
    public int getRiga() {
        return riga;
    }
    
    public char getColonna() {
        return colonna;
    }
    
    public void setPedinapresente(final boolean pedinapresenteinput) {
        this.pedinapresente = pedinapresenteinput;
    }
    
    public void setRiga(final int rigainput) {
        this.riga = rigainput;
    }
    
    public void setColonna(final char colonnainput) {
        this.colonna = colonnainput;
    }
    
    public Caselle(final int rigainput,final char colonnainput) {
        this.riga = rigainput;
        this.colonna = colonnainput;
    }
}