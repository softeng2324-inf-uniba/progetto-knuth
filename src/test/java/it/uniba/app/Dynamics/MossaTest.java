package it.uniba.app.Dynamics;

import org.junit.jupiter.api.Test;

import static it.uniba.app.Main.InsiemeCostanti.INDICEDUE;
import static it.uniba.app.Main.InsiemeCostanti.INDICETRE;
import static it.uniba.app.Main.InsiemeCostanti.INDICEUNO;
import static it.uniba.app.Main.InsiemeCostanti.INDICEZERO;
import static it.uniba.app.Main.InsiemeCostanti.INDICEQUATTRO;
import static it.uniba.app.Main.InsiemeCostanti.INDICESEI;
import static it.uniba.app.Main.InsiemeCostanti.INDICECINQUE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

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
    private ListaComandi comando;
    private static final int INDICENONVALIDO = 9;
    /**
     * Inizializzazioni preliminari ai test.
     */
    @BeforeEach
    void setUp() {
        tavoliere = new Tavoliere();
        mossa = new Mossa();
        comando = new ListaComandi();
    }
    //Test riguardanti la funzione spostamento().
    @Test
    @DisplayName("Controlla che nel caso di turno del rosso venga effettivamente impostato a true.")
    void testSpostamentoTurnoRosso() {
        int[]indiciCaselle = {INDICEZERO, INDICEUNO, INDICEDUE, INDICETRE}; //indici casuali validi.
        turnoRosso = true;

        mossa.spostamento(indiciCaselle, tavoliere, turnoRosso);

        assertTrue(tavoliere.getTavoliere()[INDICETRE][INDICEDUE].getPedina().getColoreBoolean(),
        "il colore dev'essere rosso");
    }
    @Test
    @DisplayName("Controlla che nel caso di turno del blu venga effettivamente impostato a false.")
    void testSpostamentoTurnoNonRosso() {
        int[]indiciCaselle = {INDICEZERO, INDICEUNO, INDICEDUE, INDICETRE}; //indici casuali validi.
        turnoRosso = false;

        mossa.spostamento(indiciCaselle, tavoliere, turnoRosso);

        assertFalse(tavoliere.getTavoliere()[INDICETRE][INDICEDUE].getPedina().getColoreBoolean(),
        "il colore dev'essere blu");
    }
    @Test
    @DisplayName("Controlla che la pedina che l'utente desidera spostare"
    + "venga effettivamente creata nella nuova casella.")
    void testSpostamentoPedinaCreazione() {

        int[] indiciCaselle = {INDICEZERO, INDICEUNO, INDICEDUE, INDICETRE}; //indici casuali validi.
        turnoRosso = true;

        mossa.spostamento(indiciCaselle, tavoliere, turnoRosso);

        assertTrue(tavoliere.getTavoliere()[INDICETRE][INDICEDUE].isPedinapresente(),
        "la pedina dev'essere presente");
    }
    @Test
    @DisplayName("Controlla che la pedina che l'utente desidera spostare"
    + "venga effettivamente elimiinata dalla vecchia casella.")
    void testSpostamentoPedinaRimozione() {

        int[] indiciCaselle = {INDICEZERO, INDICEUNO, INDICEDUE, INDICETRE}; //indici casuali validi.
        turnoRosso = true;

        mossa.spostamento(indiciCaselle, tavoliere, turnoRosso);

        assertFalse(tavoliere.getTavoliere()[INDICEUNO][INDICEZERO].isPedinapresente(),
        "la pedina non dev'essere presente");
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
    //Test per la funzione partitaFinita(Tavoliere tavolierePartita)
    @Test
    @DisplayName("Controlla che la funzione restituisca il messaggio atteso")
    void testPartitaFinitaRosso() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        for (int i = 0; i < tavoliere.getLATO(); i++) {
            for (int j = 0; j < tavoliere.getLATO(); j++) {
                tavoliere.getTavoliere()[i][j].setPedina(true);
                tavoliere.getTavoliere()[i][j].setPedinapresente(true);
            }
        }
        mossa.partitaFinita(tavoliere);
        String msgAtteso = "Tavoliere pieno. La partita è finita.\nIl risultato è di: "
        + mossa.getContPedineRosso() + " pedine a "
        + mossa.getContPedineBlu() + "\nVince il giocatore con le pedine rosse!";
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il messaggio atteso")
    void testPartitaFinitaBlu() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        for (int i = 0; i < tavoliere.getLATO(); i++) {
            for (int j = 0; j < tavoliere.getLATO(); j++) {
                tavoliere.getTavoliere()[i][j].setPedina(false);
                tavoliere.getTavoliere()[i][j].setPedinapresente(true);
            }
        }
        mossa.partitaFinita(tavoliere);
        String msgAtteso = "Tavoliere pieno. La partita è finita.\nIl risultato è di: "
        + mossa.getContPedineRosso() + " pedine a "
        + mossa.getContPedineBlu() + "\nVince il giocatore con le pedine blu!";
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il messaggio atteso")
    void testPartitaFinitaPari() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        comando.gioca(tavoliere);
        mossa.partitaFinita(tavoliere);
        String msgAtteso = "Tavoliere pieno. La partita è finita.\nIl risultato è di: "
        + mossa.getContPedineRosso() + " pedine a " + mossa.getContPedineBlu() + "\nParità!";
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
}
