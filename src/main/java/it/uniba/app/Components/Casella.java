package it.uniba.app.Components;

/**
 * Classe entity
 * Oggetto Casella, caratterizzato da indice di riga e di colonna e da una pedina, che può essere presente o meno.
 */
public class Casella {
    private boolean pedinapresente = false;
    private int riga;
    private char colonna;
    private Pedina pedina;
    private boolean blocked = false;

    /**
     * Costruttore oggetto Casella.
     * @param colonnainput
     * @param rigainput
     */
    public Casella(final int rigainput, final char colonnainput) {
        this.riga = rigainput;
        this.colonna = colonnainput;
    }

    /**
     * Restituisce il valore dell'attributo pedina.
     * @return
     */
    public Pedina getPedina() {
        Pedina pedinatemp = new Pedina(this.pedina.getColoreBoolean());
        return pedinatemp;
    }

    /**
     * Imposta il valore dell'attributo pedina.
     * @param isRosso
     */
    public void setPedina(final boolean isRosso) {
        this.pedina = new Pedina(isRosso);
    }

    /**
     * Rimuove la pedina dalla casella, impostando a null l'attributo corrispondente.
     */
    public void removePedina() {
        this.pedina = null;
    }

    /**
     * Restituisce vero se la casella è occupata da una pedina.
     * @return
     */
    public boolean isPedinapresente() {
        return pedinapresente;
    }

    /**
     * Restituisce il valore dell'attributo riga.
     * @return
     */
    public int getRiga() {
        return riga;
    }

    /**
     * Restituisce il valore dell'attributo colonna.
     * @return
     */
    public char getColonna() {
        return colonna;
    }

    /**
     * Imposta il valore dell'attributo pedinapresente.
     * @param pedinapresenteinput
     */
    public void setPedinapresente(final boolean pedinapresenteinput) {
        this.pedinapresente = pedinapresenteinput;
    }

    /**
     * Imposta il valore dell'attributo riga.
     * @param rigainput
     */
    public void setRiga(final int rigainput) {
        this.riga = rigainput;
    }

    /**
     * Imposta il valore dell'attributo colonna.
     * @param colonnainput
     */
    public void setColonna(final char colonnainput) {
        this.colonna = colonnainput;
    }

    /**
     * Restituisce il valore dell'attributo blocked.
     * @return
     */
    public boolean isBlocked() {
        return this.blocked;
    }
    /**
     * Imposta il valore dell'attributo blocked.
     */
    public void setBlocked(final boolean blockedinput) {
        this.blocked = blockedinput;
    }
}
