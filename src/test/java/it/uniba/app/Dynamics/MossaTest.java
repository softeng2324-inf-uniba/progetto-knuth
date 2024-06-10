package it.uniba.app.Dynamics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import it.uniba.app.Components.Tavoliere;
import static it.uniba.app.Main.Costanti.*;

public class MossaTest {
    Tavoliere tavoliere;
    boolean turnoRosso;
    Mossa mossa;
    static final int INDICENONVALIDO = 9;
    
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
        boolean turnoRosso = true;

        mossa.creazione(indiciCaselle, tavoliere, turnoRosso);

        assertTrue(tavoliere.getTavoliere()[INDICETRE][INDICEDUE].getPedina().getColoreBoolean());
    }

    @Test
    @DisplayName("Controlla che nel caso di turno del blu venga effettivamente impostato a false.")
    void testCreazioneTurnoNonRosso() {
        int[]indiciCaselle = {INDICEZERO, INDICEUNO, INDICEDUE, INDICETRE}; //indici casuali validi.
        boolean turnoRosso = false;

        mossa.creazione(indiciCaselle, tavoliere, turnoRosso);

        assertFalse(tavoliere.getTavoliere()[INDICETRE][INDICEDUE].getPedina().getColoreBoolean());
    }

    @Test
    @DisplayName("Controlla che la pedina che l'utente desidera creare venga effettivamente creata.")
    void testCreazionePedina() {

        int[] indiciCaselle = {INDICEZERO, INDICEUNO, INDICEDUE, INDICETRE}; //indici casuali validi.
        boolean turnoRosso = true;

        mossa.creazione(indiciCaselle, tavoliere, turnoRosso);

        assertTrue(tavoliere.getTavoliere()[INDICETRE][INDICEDUE].isPedinapresente());
    }

    @Test
    void testIndiciNonValidi() {
        int[] indiciCaselle = { INDICEZERO, INDICEUNO, INDICENONVALIDO, INDICENONVALIDO};

        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
           mossa.creazione(indiciCaselle, tavoliere, true);
        });
    }

    
}
