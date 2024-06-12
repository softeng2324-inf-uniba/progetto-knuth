package it.uniba.app.Dynamics;

import org.junit.jupiter.api.Test;

import static it.uniba.app.Main.Costanti.INDICEDUE;
import static it.uniba.app.Main.Costanti.INDICETRE;
import static it.uniba.app.Main.Costanti.INDICEUNO;
import static it.uniba.app.Main.Costanti.INDICEZERO;
import static it.uniba.app.Main.Costanti.INDICEQUATTRO;
import static it.uniba.app.Main.Costanti.INDICESEI;
import static it.uniba.app.Main.Costanti.INDICECINQUE;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import it.uniba.app.Components.Tavoliere;
import it.uniba.app.Components.Casella;

/**
 * Classe di test per le funzioni relative alla classe Mossa.
 */
class MossaTest {
    private Tavoliere tavoliere;
    private Mossa mossa;
    private boolean turnoRosso;
    private static final int INDICENONVALIDO = 9;
    /**
     * Inizializzazioni preliminari ai test.
     */
    @BeforeEach
    void setUp() {
        tavoliere = new Tavoliere();
        mossa = new Mossa();
    }
    //Test riguardanti la funzione creazione().
    @Test
    @DisplayName("Controlla che nel caso di turno del rosso venga effettivamente impostato a true.")
    void testCreazioneTurnoRosso() {
        int[]indiciCaselle = {INDICEZERO, INDICEUNO, INDICEDUE, INDICETRE}; //indici casuali validi.
        turnoRosso = true;

        mossa.creazione(indiciCaselle, tavoliere, turnoRosso);

        assertTrue(tavoliere.getTavoliere()[INDICETRE][INDICEDUE].getPedina().getColoreBoolean(),
        "il colore dev'essere rosso");
    }
    @Test
    @DisplayName("Controlla che nel caso di turno del blu venga effettivamente impostato a false.")
    void testCreazioneTurnoNonRosso() {
        int[]indiciCaselle = {INDICEZERO, INDICEUNO, INDICEDUE, INDICETRE}; //indici casuali validi.
        turnoRosso = false;

        mossa.creazione(indiciCaselle, tavoliere, turnoRosso);

        assertFalse(tavoliere.getTavoliere()[INDICETRE][INDICEDUE].getPedina().getColoreBoolean(),
        "il colore dev'essere blu");
    }
    @Test
    @DisplayName("Controlla che la pedina che l'utente desidera creare venga effettivamente creata.")
    void testCreazionePedina() {

        int[] indiciCaselle = {INDICEZERO, INDICEUNO, INDICEDUE, INDICETRE}; //indici casuali validi.
        turnoRosso = true;

        mossa.creazione(indiciCaselle, tavoliere, turnoRosso);

        assertTrue(tavoliere.getTavoliere()[INDICETRE][INDICEDUE].isPedinapresente(),
        "la pedina dev'essere presente");
    }
    @Test
    @DisplayName("Controlla che l'app invii un'eccezione in caso di indici non validi.")
    void testIndiciNonValidi() {
        int[] indiciCaselle = {INDICEZERO, INDICEUNO, INDICENONVALIDO, INDICENONVALIDO};

        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
           mossa.creazione(indiciCaselle, tavoliere, true);
        });
    }
    //Test riguardanti la funzione ImpossibiilitaDiMovimento()
    @Test
    @DisplayName("Controlla il tavoliere, se esso è vuoto non si può svolgere nessuna mossa.")
    void testMovimento() {
        turnoRosso = true;
        assertEquals(true, mossa.impossibilitadiMovimento(turnoRosso, tavoliere),
        "La pedina non può muoversi perche' il tavoliere è vuoto.");
    }
    @Test
    @DisplayName("Controlla il caso in cui alcune pedine sono impossibilitate a muoversi.")
    void testBlockedPedina() {
        Tavoliere testTavoliere = new Tavoliere();
        Casella[][] caselle = testTavoliere.getTavoliere();
        caselle[INDICETRE][INDICETRE].setPedina(true);
        caselle[INDICETRE][INDICETRE].setBlocked(true);
        caselle[INDICETRE][INDICEQUATTRO].setPedina(true);
        caselle[INDICETRE][INDICEQUATTRO].setBlocked(true);
        caselle[INDICEQUATTRO][INDICESEI].setPedina(false);
        caselle[INDICEQUATTRO][INDICESEI].setBlocked(true);
        assertTrue(mossa.impossibilitadiMovimento(true, tavoliere),
        "La pedina non puo' muoversi.");
    }
    @Test
    @DisplayName("Controlla il caso in cui alcune pedine della riga 3 possono muoversi.")
    void testMovimentoPedina3() {
        Casella[][] caselle = tavoliere.getTavoliere();
        Comandi comando = new Comandi();
        comando.gioca(tavoliere);

        caselle[INDICETRE][INDICEDUE].setPedina(true);
        caselle[INDICETRE][INDICEDUE].setBlocked(false);
        caselle[INDICETRE][INDICETRE].setPedina(true);
        caselle[INDICETRE][INDICETRE].setBlocked(false);
        caselle[INDICETRE][INDICEQUATTRO].setPedina(true);
        caselle[INDICETRE][INDICEQUATTRO].setBlocked(false);
        caselle[INDICETRE][INDICECINQUE].setPedina(true);
        caselle[INDICETRE][INDICECINQUE].setBlocked(false);
        caselle[INDICETRE][INDICESEI].setPedina(true);
        caselle[INDICETRE][INDICESEI].setBlocked(false);
        assertFalse(mossa.impossibilitadiMovimento(true, tavoliere),
        "Le pedine possono svolgere il loro compito e muoversi.");
    }
    @Test
    @DisplayName("Controlla il caso in cui alcune pedine della riga 1 possono muoversi.")
    void testMovimentoPedina1() {
        Casella[][] caselle = tavoliere.getTavoliere();
        Comandi comando = new Comandi();
        comando.gioca(tavoliere);

        caselle[INDICEUNO][INDICEDUE].setPedina(true);
        caselle[INDICEUNO][INDICEDUE].setBlocked(false);
        caselle[INDICEUNO][INDICETRE].setPedina(true);
        caselle[INDICEUNO][INDICETRE].setBlocked(false);
        caselle[INDICEUNO][INDICEQUATTRO].setPedina(true);
        caselle[INDICEUNO][INDICEQUATTRO].setBlocked(false);
        caselle[INDICEUNO][INDICECINQUE].setPedina(true);
        caselle[INDICEUNO][INDICECINQUE].setBlocked(false);
        caselle[INDICEUNO][INDICESEI].setPedina(true);
        caselle[INDICEUNO][INDICESEI].setBlocked(false);
        assertFalse(mossa.impossibilitadiMovimento(true, tavoliere),
        "Le pedine possono svolgere il loro compito e muoversi.");
    }
    @Test
    @DisplayName("Controlla il caso in cui alcune pedine della riga 6 possono muoversi.")
    void testMovimentoPedina() {
        Casella[][] caselle = tavoliere.getTavoliere();
        Comandi comando = new Comandi();
        comando.gioca(tavoliere);
        caselle[INDICESEI][INDICEUNO].setPedina(true);
        caselle[INDICESEI][INDICEUNO].setBlocked(false);
        caselle[INDICESEI][INDICEDUE].setPedina(true);
        caselle[INDICESEI][INDICEDUE].setBlocked(false);
        caselle[INDICESEI][INDICETRE].setPedina(true);
        caselle[INDICESEI][INDICETRE].setBlocked(false);
        caselle[INDICESEI][INDICEQUATTRO].setPedina(true);
        caselle[INDICESEI][INDICEQUATTRO].setBlocked(false);
        caselle[INDICESEI][INDICECINQUE].setPedina(true);
        caselle[INDICESEI][INDICECINQUE].setBlocked(false);
        caselle[INDICESEI][INDICESEI].setPedina(true);
        caselle[INDICESEI][INDICESEI].setBlocked(false);
        assertFalse(mossa.impossibilitadiMovimento(true, tavoliere),
        "Le pedine possono svolgere il loro compito e muoversi.");
    }
}
