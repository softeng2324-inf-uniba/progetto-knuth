package it.uniba.app.Components;

import java.util.Set;

import static it.uniba.app.InsiemeCostanti.INDICECINQUE;
import static it.uniba.app.InsiemeCostanti.INDICEDUE;
import static it.uniba.app.InsiemeCostanti.INDICEQUATTRO;
import static it.uniba.app.InsiemeCostanti.INDICESEI;
import static it.uniba.app.InsiemeCostanti.INDICEUNO;
import static it.uniba.app.InsiemeCostanti.INDICEZERO;

import java.util.HashSet;

/**
 * Classe entity
 * Oggetto Tavoliere, caratterizzato da un tavoliere vero e proprio e un attributo lato.
 */
public class Tavoliere {

    private static final int LATO = 7;

    private Casella[][] tavoliere = new Casella[LATO][LATO];
    private int caselleBloccate = 0;
    private Set<Casella> blacklist1a1 = new HashSet<>();
    private Set<Casella> blacklist2a1 = new HashSet<>();
    private Set<Casella> blacklist1g1 = new HashSet<>();
    private Set<Casella> blacklist2g1 = new HashSet<>();
    private Set<Casella> blacklist1a7 = new HashSet<>();
    private Set<Casella> blacklist2a7 = new HashSet<>();
    private Set<Casella> blacklist1g7 = new HashSet<>();
    private Set<Casella> blacklist2g7 = new HashSet<>();
    private Set<Casella> blacklist1 = new HashSet<>();
    private Set<Casella> blacklist2 = new HashSet<>();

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
        setBlacklist1();
        setBlacklist2();
    }

    /**
     * Costruttore dell'oggetto Tavoliere con una data matrice.
     * @param tavoliereinput
     */
    public Tavoliere(final Casella[][] tavoliereinput) {
        for (int i = 0; i < LATO; i++) {
            for (int j = 0; j < LATO; j++) {
                tavoliere[i][j] = tavoliereinput[i][j];
            }
        }
        setBlacklist1();
        setBlacklist2();
    }
     /**
     * Funzione per togliere le pedine dal tavoliere a fine gioco.
     */
    public void pulisciTavoliere() {
        for (int i = 0; i < LATO; i++) {
            char letter = 'a';
            for (int j = 0; j < LATO; j++) {
                tavoliere[i][j] = new Casella((i + 1), letter);
                tavoliere[i][j].setPedinapresente(false);
                letter++;
            }
        }
        caselleBloccate = 0;
        setBlacklist1();
        setBlacklist2();
    }

    /**
     * Restituisce l'attributo caselleBloccate.
     * @return
     */
    public int getCaselleBloccate() {
        return this.caselleBloccate;
    }

    /**
     * Imposta l'attributo caselleBloccate.
     * @param caselleBloccateInput
     */
    public void setCaselleBloccate(final int caselleBloccateInput) {
        this.caselleBloccate = caselleBloccateInput;
    }

    /**
     * Imposta l'attributo blacklist1a1.
     */
    public void setBlacklist1a1() {
        Set<Casella> blacklist = new HashSet<>();

        blacklist.add(this.tavoliere[INDICEZERO][INDICEUNO]);
        blacklist.add(this.tavoliere[INDICEUNO][INDICEZERO]);
        blacklist.add(this.tavoliere[INDICEUNO][INDICEUNO]);

        this.blacklist1a1 = blacklist;
    }

    /**
     * Imposta l'attributo blacklist1g1.
     */
    public void setBlacklist1g1() {
        Set<Casella> blacklist = new HashSet<>();

        blacklist.add(this.tavoliere[INDICEZERO][INDICECINQUE]);
        blacklist.add(this.tavoliere[INDICEUNO][INDICESEI]);
        blacklist.add(this.tavoliere[INDICEUNO][INDICECINQUE]);

        this.blacklist1g1 = blacklist;
    }

    /**
     * Imposta l'attributo blacklist1a7.
     */
    public void setBlacklist1a7() {
        Set<Casella> blacklist = new HashSet<>();

        blacklist.add(this.tavoliere[INDICESEI][INDICEUNO]);
        blacklist.add(this.tavoliere[INDICECINQUE][INDICEZERO]);
        blacklist.add(this.tavoliere[INDICECINQUE][INDICEUNO]);

        this.blacklist1a7 = blacklist;
    }

    /**
     * Imposta l'attributo blacklist1g7.
     */
    public void setBlacklist1g7() {
        Set<Casella> blacklist = new HashSet<>();

        blacklist.add(this.tavoliere[INDICESEI][INDICECINQUE]);
        blacklist.add(this.tavoliere[INDICECINQUE][INDICESEI]);
        blacklist.add(this.tavoliere[INDICECINQUE][INDICECINQUE]);

        this.blacklist1g7 = blacklist;
    }

    /**
     * Imposta l'attributo blacklist1.
     */
    public void setBlacklist1() {

        Set<Casella> blacklist = new HashSet<>();

        setBlacklist1a1();
        setBlacklist1a7();
        setBlacklist1g1();
        setBlacklist1g7();
        blacklist.addAll(blacklist1a1);
        blacklist.addAll(blacklist1g1);
        blacklist.addAll(blacklist1a7);
        blacklist.addAll(blacklist1g7);

        this.blacklist1 = blacklist;
    }

    /**
     * Restituisce l'attributo blacklist1a1.
     */
    public Set<Casella> getBlacklist1a1() {
        Set<Casella> s = new HashSet<>();
        s.addAll(this.blacklist1a1);
        return s;
    }

    /**
     * Restituisce l'attributo blacklist1g1.
     */
    public Set<Casella> getBlacklist1g1() {
        Set<Casella> s = new HashSet<>();
        s.addAll(this.blacklist1g1);
        return s;
    }

    /**
     * Restituisce l'attributo blacklist1a7.
     */
    public Set<Casella> getBlacklist1a7() {
        Set<Casella> s = new HashSet<>();
        s.addAll(this.blacklist1a7);
        return s;
    }

    /**
     * Restituisce l'attributo blacklist1g7.
     */
    public Set<Casella> getBlacklist1g7() {
        Set<Casella> s = new HashSet<>();
        s.addAll(this.blacklist1g7);
        return s;
    }

    /**
     * Restituisce l'attributo blacklist1.
     */
    public Set<Casella> getBlacklist1() {
        Set<Casella> s = new HashSet<>();
        s.addAll(this.blacklist1);
        return s;
    }

    /**
     * Imposta l'attributo blacklist2a1.
     */
    public void setBlacklist2a1() {
        Set<Casella> blacklist = new HashSet<>();

        blacklist.add(this.tavoliere[INDICEZERO][INDICEDUE]);
        blacklist.add(this.tavoliere[INDICEUNO][INDICEDUE]);
        blacklist.add(this.tavoliere[INDICEDUE][INDICEDUE]);
        blacklist.add(this.tavoliere[INDICEDUE][INDICEUNO]);
        blacklist.add(this.tavoliere[INDICEDUE][INDICEZERO]);

        this.blacklist2a1 = blacklist;
    }

    /**
     * Imposta l'attributo blacklist2g1.
     */
    public void setBlacklist2g1() {
        Set<Casella> blacklist = new HashSet<>();

        blacklist.add(this.tavoliere[INDICEZERO][INDICEQUATTRO]);
        blacklist.add(this.tavoliere[INDICEUNO][INDICEQUATTRO]);
        blacklist.add(this.tavoliere[INDICEDUE][INDICEQUATTRO]);
        blacklist.add(this.tavoliere[INDICEDUE][INDICECINQUE]);
        blacklist.add(this.tavoliere[INDICEDUE][INDICESEI]);

        this.blacklist2g1 = blacklist;
    }

    /**
     * Imposta l'attributo blacklist2a7.
     */
    public void setBlacklist2a7() {
        Set<Casella> blacklist = new HashSet<>();

        blacklist.add(this.tavoliere[INDICESEI][INDICEDUE]);
        blacklist.add(this.tavoliere[INDICECINQUE][INDICEDUE]);
        blacklist.add(this.tavoliere[INDICEQUATTRO][INDICEDUE]);
        blacklist.add(this.tavoliere[INDICEQUATTRO][INDICEUNO]);
        blacklist.add(this.tavoliere[INDICEQUATTRO][INDICEZERO]);

        this.blacklist2a7 = blacklist;
    }

    /**
     * Imposta l'attributo blacklist2g7.
     */
    public void setBlacklist2g7() {
        Set<Casella> blacklist = new HashSet<>();

        blacklist.add(this.tavoliere[INDICESEI][INDICEQUATTRO]);
        blacklist.add(this.tavoliere[INDICECINQUE][INDICEQUATTRO]);
        blacklist.add(this.tavoliere[INDICEQUATTRO][INDICEQUATTRO]);
        blacklist.add(this.tavoliere[INDICEQUATTRO][INDICECINQUE]);
        blacklist.add(this.tavoliere[INDICEQUATTRO][INDICESEI]);

        this.blacklist2g7 = blacklist;
    }

    /**
     * Imposta l'attributo blacklist2.
     */
    public void setBlacklist2() {

        Set<Casella> blacklist = new HashSet<>();

        setBlacklist2a1();
        setBlacklist2a7();
        setBlacklist2g1();
        setBlacklist2g7();
        blacklist.addAll(blacklist2a1);
        blacklist.addAll(blacklist2g1);
        blacklist.addAll(blacklist2a7);
        blacklist.addAll(blacklist2g7);

        this.blacklist2 = blacklist;
    }

    /**
     * Restituisce l'attributo blacklist2a1.
     */
    public Set<Casella> getBlacklist2a1() {
        Set<Casella> s = new HashSet<>();
        s.addAll(this.blacklist2a1);
        return s;
    }

    /**
     * Restituisce l'attributo blacklist2g1.
     */
    public Set<Casella> getBlacklist2g1() {
        Set<Casella> s = new HashSet<>();
        s.addAll(this.blacklist2g1);
        return s;
    }

    /**
     * Restituisce l'attributo blacklist2a7.
     */
    public Set<Casella> getBlacklist2a7() {
        Set<Casella> s = new HashSet<>();
        s.addAll(this.blacklist2a7);
        return s;
    }

    /**
     * Restituisce l'attributo blacklist2g7.
     */
    public Set<Casella> getBlacklist2g7() {
        Set<Casella> s = new HashSet<>();
        s.addAll(this.blacklist2g7);
        return s;
    }

    /**
     * Restituisce l'attributo blacklist2.
     */
    public Set<Casella> getBlacklist2() {
        Set<Casella> s = new HashSet<>();
        s.addAll(this.blacklist2);
        return s;
    }
}
