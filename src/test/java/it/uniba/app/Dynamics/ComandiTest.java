package it.uniba.app.Dynamics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static it.uniba.app.Main.Costanti.INDICESEI;
import static it.uniba.app.Main.Costanti.INDICEZERO;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import it.uniba.app.Components.Tavoliere;
import it.uniba.app.Dynamics.Comandi.Colore;;

/**
 * Classe di test per le funzioni relative alla classe Comandi.
 */
class ComandiTest {

        private Tavoliere tavoliere;
        private Comandi comando;
        private static final String PARTITAINCORSO = "Una partita e' gia' in corso, impossibile avviarne una nuova";

        /**
         * Inizializzazioni preliminari ai test.
         */
        @BeforeEach
        void setUp() {
            tavoliere = new Tavoliere();
            comando = new Comandi();
        }

        @Test
        @DisplayName("Controlla che venga restituito correttamente il messaggio in caso di partita gia' in corso.")
        void testMessaggioPartitaGiaInCorso() {
            ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
            PrintStream outputOriginale = System.out;
            System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));

            comando.setPartitaInCorso(true);
            comando.gioca(tavoliere);

            System.setOut(outputOriginale);
            String messaggioAtteso = PARTITAINCORSO.replace("\r\n", "\n").trim();
            String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();

            assertEquals(messaggioAtteso, messaggioEffettivo,
            "le due stringhe devono corrispondere");
    }

    @Test
    @DisplayName("Controlla che in caso non ci sia nessuna partita in corso, venga messa a true partitaInCorso.")
    void testPartitaNonInCorso() {
        comando.setPartitaInCorso(false);
        comando.gioca(tavoliere);

        assertTrue(comando.isPartitaInCorso(),
        "la partita dev'essere in corso");
    }

    @Test
    @DisplayName("Controlla che sia messa correttamente una pedina nella casella sei-zero")
    void testPedinaSeiZero() {

        comando.gioca(tavoliere);

        assertTrue(tavoliere.getTavoliere()[INDICESEI][INDICEZERO].isPedinapresente(),
        "la pedina dev'essere posizionata nella casella a-7");
    }

    @Test
    @DisplayName("Controlla che sia messa correttamente una pedina nella casella zero-zero.")
    void testPedinaZeroZero() {

        comando.gioca(tavoliere);

        assertTrue(tavoliere.getTavoliere()[INDICEZERO][INDICEZERO].isPedinapresente(),
        "la pedina dev'essere posizionata nella casella a-1");
    }

    @Test
    @DisplayName("Controlla che sia messa correttamente una pedina nella casella zero-sei")
    void testPedinaZeroSei() {

        comando.gioca(tavoliere);

        assertTrue(tavoliere.getTavoliere()[INDICEZERO][INDICESEI].isPedinapresente(),
        "la pedina dev'essere posizionata nella casella g-1");
    }

    @Test
    @DisplayName("Controlla che sia messa correttamente una pedina nella casella sei-sei")
    void testPedinaSeiSei() {

        comando.gioca(tavoliere);

        assertTrue(tavoliere.getTavoliere()[INDICESEI][INDICESEI].isPedinapresente(),
        "la pedina dev'essere posizionata nella casella g-7");
    }

    @Test
    @DisplayName("Controlla che l'orario di inizio partita non sia nullo.")
    void testOrarioNonNullo() {
        comando.gioca(tavoliere);

        assertNotNull(comando.getOrarioInizio(),
        "deve restituire un orario valido, ovvero non nullo");
    }

    //Test per la funzione esci()
    @Test
    @DisplayName("Controllo della funzione esci() nel caso in cui l'utente voglia uscire dall'app")
    void testEsciAccepted() {
        Scanner sc = new Scanner("Si\n");
        String result = comando.esci(sc);
        assertEquals("si", result, "l'app si chiude se l'utente dice si");
    }

    @Test
    @DisplayName("Controllo della funzione esci() nel caso in cui l'utente non voglia uscire dall'app")
    void testEsciDeclined() {
        Scanner sc = new Scanner("No\n");
        String result = comando.esci(sc);
        assertEquals("no", result, "l'app non si chiude se l'utente dice no");
    }

    @Test
    @DisplayName("Controllo della funzione esci() nel caso in cui l'utente dà un input non comprensibile")
    void testEsciIndecided() {
        Scanner sc = new Scanner("Maybe\n");
        String result = comando.esci(sc);
        assertEquals("si", result, "l'app si chiude se l'utente dà un input non comprensibile");
    }

    //Test per la funzione setYesAlias()
    @Test
    @DisplayName("Controllo della funzione setYesAlias() se l'elemento è presente nell'insieme")
    void testSetYesAliasElementoPresente() {
        Set<String> alias = comando.setYesAlias();
        String elPresente = "si";
        assertTrue(alias.contains(elPresente), "si fa parte dell'insieme setYesAlias");
    }

    @Test
    @DisplayName("Controllo della funzione setYesAlias() se l'elemento non è presente nell'insieme")
    void testSetYesAliasElementoNonPresente() {
        Set<String> alias = comando.setYesAlias();
        String elPresente = "no";
        assertFalse(alias.contains(elPresente), "no non fa parte dell'insieme setYesAlias");
    }

    //Test per la funzione setNoAlias()
    @Test
    @DisplayName("Controllo della funzione setNoAlias() se l'elemento è presente nell'insieme")
    void testSetNoAliasElementoPresente() {
        Set<String> alias = comando.setNoAlias();
        String elPresente = "no";
        assertTrue(alias.contains(elPresente), "no fa parte dell'insieme setNoAlias");
    }

    @Test
    @DisplayName("Controllo della funzione setNoAlias() se l'elemento non è presente nell'insieme")
    void testSetNosAliasElementoNonPresente() {
        Set<String> alias = comando.setNoAlias();
        String elPresente = "si";
        assertFalse(alias.contains(elPresente), "si non fa parte dell'insieme setNoAlias");
    }

    //Test per la funzione cronologiaMosse()
    @Test
    @DisplayName("Controlla che cronologiaMosse() dià l'output aspettato nel caso in cui la lista sia vuota")
    void testCronMosseEmpty() {
        final String mexAtteso = "Non è stata fatta alcuna mossa.";
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));

        List<String> list = new ArrayList<>();
        comando.setPartitaInCorso(true);
        comando.cronologiaMosse(list, comando.isPartitaInCorso());

        System.setOut(outputOriginale);
        String messaggioAtteso = mexAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();

        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }

    @Test
    @DisplayName("Controlla che cronologiaMosse() dià l'output aspettato nel caso in cui la partita non è in corso")
    void testCronMossePartitaNonInCorso() {
        final String mexAtteso = "Non puoi visualizzare la cronologia delle mosse senza una partita in corso.";
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));

        List<String> list = new ArrayList<>();
        comando.setPartitaInCorso(false);
        comando.cronologiaMosse(list, comando.isPartitaInCorso());

        System.setOut(outputOriginale);
        String messaggioAtteso = mexAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();

        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }

    @Test
    @DisplayName("Controlla che cronologiaMosse() non dia eccezione nel caso in cui la lista sia non vuota")
    void testCronMosseNotEmpty() {
        List<String> list = new ArrayList<>();
        comando.setPartitaInCorso(true);
        list.add("a1-a2");
        list.add("a3-d2");
        assertDoesNotThrow(() -> comando.cronologiaMosse(list, comando.isPartitaInCorso()));
    }

    //Test sulla funzione areYouSure()
    @Test
    @DisplayName("Controllo della funzione areYouSure() nel caso in cui l'utente scriva un elemento di setYesAlias")
    void testAreYouSureYesAlias() {
        Scanner sc = new Scanner("Si\n");
        boolean result = comando.areYouSure("Elemendo di setYesAlias", sc);
        assertEquals(true, result, "l'utente vuole fare l'operazione");
    }

    @Test
    @DisplayName("Controllo della funzione areYouSure() nel caso in cui l'utente scriva un elemento di setNoAlias")
    void testAreYouSureNoAlias() {
        Scanner sc = new Scanner("No\n");
        boolean result = comando.areYouSure("Elemendo di setNoAlias", sc);
        assertEquals(false, result, "l'utente non vuole fare l'operazione");
    }

    @Test
    @DisplayName("Controllo della funzione areYouSure() nel caso nel caso in cui l'utente scriva un elemento ambiguo")
    void testAreYouSureIndecided() {
        Scanner sc = new Scanner("Maybe\n");
        boolean result = comando.areYouSure("Nessun insieme", sc);
        assertEquals(true, result, "l'utente non dà un input comprensibile");
    }

    //Test sulla funzione isMyTurn()
    @Test
    @DisplayName("Controllo della funzione isMyTurn() nel caso nel caso in cui sia il turno del rosso")
    void testIsMyTurnRosso() {
        Colore colore = comando.isMyTurn(true);
        assertEquals(Colore.rosso, colore, "se turnoRosso è true, allora il turno è del rosso");
    }

    @Test
    @DisplayName("Controllo della funzione isMyTurn() nel caso nel caso in cui sia il turno del blu")
    void testIsMyTurnoBlu() {
        Colore colore = comando.isMyTurn(false);
        assertEquals(Colore.blu, colore, "se turnoRosso è false, allora il turno è del blu");
    }

    //Test della funzione help()
    @Test
    @DisplayName("Controlla che l'output di /help sia mostrato per intero e correttamente.")
    void testOutputHelp() {
        ByteArrayOutputStream outputDiStampa = new ByteArrayOutputStream();
        PrintStream outputOrig = System.out;
        System.setOut(new PrintStream(outputDiStampa, true, StandardCharsets.UTF_8));
        Comandi comandoHelp = new Comandi();
        comandoHelp.help();
        System.setOut(outputOrig);

        String expectedOutput = "I comandi a tua disposizione sono i seguenti:\n"
        + "/gioca: il comando mostra il tavoliere con le pedine in posizione iniziale\n"
        + "/vuoto: il comando mostra il tavoliere con 49 caselle vuote e righe e colonne numerate.\n"
        + "/tavoliere: il comando suggerisce /gioca se la partita non e' inziata,\n"
        + "            in caso contrario mostra la posizione delle pedine sul tavoliere.\n"
        + "/qualimosse: il comando suggerisce /gioca se la partita non e' inziata mentre se\n"
        + "\t      il gioco e' iniziato mostra le mosse che puo' svolgere un giocatore evidenziando:\n"
        + "\t     1. In giallo le caselle raggiungibili con mosse che generano una nuova pedina;\n"
        + "\t     2. In arancione le caselle raggiungibili con mosse che contengono un salto;\n"
        + "\t     3. In rosa le caselle raggiungibili in entrambi i modi precedenti.\n"
        + "/abbandona: il comando permette d'abbandonare il gioco in base\n"
        + "\t     alla risposta da parte dell'utente.\n"
        + "\t     Se la conferma e' positiva l'app annuncia che l'avversario e' il vincitore per\n"
        + "\t     causa abbandono e infine comunica il numero di pedine rimaste dell'avversario;\n"
        + "\t     Se la conferma e' negativa la partita continua normalmente.\n"
        + "/esci: il comando permette di uscire e chiudere l'app in base alla risposta del giocatore\n"
        + "\tSe la conferma e' positiva si chiude l'app;\n"
        + "\tSe la conferma e' negativa l'app si predispone a ricevere nuovi comandi.\n"
        + "/mosse: il comando mostra la storia delle mosse effettuate.\n"
        + "/tempo: il comando mostra il tempo trascorso dall'inzio partita.\n"
        + "/blocca xn: il comando mostra le caselle non accessibili.Non e' possibile:\n"
        + "\t     1. bloccare le caselle di partenza;\n"
        + "\t     2. bloccare le caselle adiacenti a quelle di partenza;\n"
        + "\t     3. bloccare le caselle a distanza 2 da quelle di partenza.";
        assertEquals(expectedOutput, outputDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim(),
        "L'output di help deve essere uguale a quello presente in /help.");
    }

    //Test della funzione tempoTrascorso()
    @Test
    @DisplayName("Controlla che output di /tempo sia giusto in caso non ci sia nessuna partita in corso.")
    void testOutputTempo() {
        ByteArrayOutputStream outputStampa = new ByteArrayOutputStream();
        PrintStream outOriginal = System.out;
        System.setOut(new PrintStream(outputStampa, true, StandardCharsets.UTF_8));
        Comandi comandotempoTras = new Comandi();
        comandotempoTras.tempoTrascorso();

        String expectedOutput = "Non e' possibile visionare il tempo perche' non e' in corso nessuna partita";
        assertEquals(expectedOutput, outputStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim(),
        "Non si calcola il tempo se la partita non e' in corso.");
        System.setOut(outOriginal);
    }

    //Test sulla funzione turnoColor()
    @Test
    @DisplayName("Controllo della funzione turnoColor() nel caso nel caso in cui sia il turno del rosso")
    void testturnoColorRosso() {
        String colore = comando.turnoColor(true);
        assertEquals("rosso", colore, "se turnoRosso è true, allora il turno è del rosso");
    }

    @Test
    @DisplayName("Controllo della funzione turnoColor() nel caso nel caso in cui sia il turno del blu")
    void testturnoColorBlu() {
        String colore = comando.turnoColor(false);
        assertEquals("blu", colore, "se turnoRosso è false, allora il turno è del blu");
    }

}
