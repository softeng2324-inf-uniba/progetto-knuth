package it.uniba.app.Dynamics;

import org.junit.jupiter.api.Test;

import static it.uniba.app.Main.Costanti.INDICEDUE;
import static it.uniba.app.Main.Costanti.INDICETRE;
import static it.uniba.app.Main.Costanti.INDICEUNO;
import static it.uniba.app.Main.Costanti.INDICEZERO;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import it.uniba.app.Components.Tavoliere;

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
}
