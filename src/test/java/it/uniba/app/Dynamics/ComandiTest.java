package it.uniba.app.Dynamics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static it.uniba.app.Main.Costanti.INDICESEI;
import static it.uniba.app.Main.Costanti.INDICEZERO;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.DisplayName;
import it.uniba.app.Components.Tavoliere;

/**
 * Classe di test per le funzioni relative alla classe Comandi.
 */
class ComandiTest {

        private Tavoliere tavoliere;
        private Comandi comando;
        private final String partitaGiaInCorso = "Una partita e' gia' in corso, impossibile avviarne una nuova\n";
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
            System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8)));

            comando.setPartitaInCorso(true);
            comando.gioca(tavoliere);

            System.setOut(outputOriginale);
            String messaggioAtteso = partitaGiaInCorso.replace("\r\n", "\n").trim();
            String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8)).replace("\r\n", "\n").trim();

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
}
