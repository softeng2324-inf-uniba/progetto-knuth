package it.uniba.app.Dynamics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.DisplayName;
import it.uniba.app.Components.Tavoliere;
import static it.uniba.app.Main.Costanti.*;

public class ComandiTest {

        Tavoliere tavoliere;
        Comandi comando;
                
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
            System.setOut(new PrintStream(contenutoDiStampa));

            comando.setPartitaInCorso(true);
            comando.gioca(tavoliere);

            System.setOut(outputOriginale);

            String messaggioAtteso = "Una partita e' gia' in corso, impossibile avviarne una nuova\n".replace("\r\n", "\n").trim();
            String messaggioEffettivo = contenutoDiStampa.toString().replace("\r\n", "\n").trim();
            
            assertEquals(messaggioAtteso, messaggioEffettivo);
    }

    @Test
    @DisplayName("Controlla che in caso non ci sia nessuna partita in corso, venga messa a true partitaInCorso.")
    void testPartitaNonInCorso() {
        comando.setPartitaInCorso(false);
        comando.gioca(tavoliere);

        assertTrue(comando.isPartitaInCorso());
    }

    @Test
    @DisplayName("Controlla che sia messa correttamente una pedina nella casella sei-zero")
    void testPedinaSeiZero(){
        
        comando.gioca(tavoliere);

        assertTrue(tavoliere.getTavoliere()[INDICESEI][INDICEZERO].isPedinapresente());
    }

    @Test
    @DisplayName("Controlla che sia messa correttamente una pedina nella casella zero-zero.")
    void testPedinaZeroZero(){
        
        comando.gioca(tavoliere);

        assertTrue(tavoliere.getTavoliere()[INDICEZERO][INDICEZERO].isPedinapresente());
    }

    @Test
    @DisplayName("Controlla che sia messa correttamente una pedina nella casella zero-sei")
    void testPedinaZeroSei(){
        
        comando.gioca(tavoliere);

        assertTrue(tavoliere.getTavoliere()[INDICEZERO][INDICESEI].isPedinapresente());
    }

    @Test
    @DisplayName("Controlla che sia messa correttamente una pedina nella casella sei-sei")
    void testPedinaSeiSei(){
        
        comando.gioca(tavoliere);

        assertTrue(tavoliere.getTavoliere()[INDICESEI][INDICESEI].isPedinapresente());
    }

    @Test
    @DisplayName("Controlla che l'orario di inizio partita non sia nullo.")
    void testOrarioNonNullo() {
        comando.gioca(tavoliere);
        
        assertNotNull(comando.getOrarioInizio());
    }
}
