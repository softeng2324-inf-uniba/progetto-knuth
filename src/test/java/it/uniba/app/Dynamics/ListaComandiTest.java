package it.uniba.app.Dynamics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static it.uniba.app.Main.InsiemeCostanti.INDICECINQUE;
import static it.uniba.app.Main.InsiemeCostanti.INDICEDUE;
import static it.uniba.app.Main.InsiemeCostanti.INDICENOVE;
import static it.uniba.app.Main.InsiemeCostanti.INDICEQUATTRO;
import static it.uniba.app.Main.InsiemeCostanti.INDICESEI;
import static it.uniba.app.Main.InsiemeCostanti.INDICETRE;
import static it.uniba.app.Main.InsiemeCostanti.INDICEUNO;
import static it.uniba.app.Main.InsiemeCostanti.INDICEZERO;
import it.uniba.app.Dynamics.ListaComandi.Colore;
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

import it.uniba.app.Components.Casella;
import it.uniba.app.Components.Tavoliere;

/**
 * Classe di test per le funzioni relative alla classe Comandi.
 */
class ListaComandiTest {

        private Tavoliere tavoliere;
        private ListaComandi comando;
        private Mossa mossa;
        private static final String PARTITAINCORSO = "Una partita e' gia' in corso, impossibile avviarne una nuova";

        /**
         * Inizializzazioni preliminari ai test.
         */
        @BeforeEach
        void setUp() {
            tavoliere = new Tavoliere();
            comando = new ListaComandi();
            mossa = new Mossa();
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
    //Test per la funzione qualimosse(final Tavoliere tavolierePartita, final boolean turnoRosso)
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio"
    + "in caso non ci sia alcuna aprtita in corso")
    void testQualiMossePartitaNonInCorso() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Non c'è alcuna partita in corso. Iniziane una digitando il comando /gioca.";
        comando.qualimosse(tavoliere, true);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il tavoliere atteso"
    + "con le pedine poste in configurazione iniziale (turno: Rosso)")
    void testQualiMosseConfIniziale() {
        comando.gioca(tavoliere);
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        StringBuilder valoreAtteso = new StringBuilder();
        char letter = 'a';
        for (int j = 0; j < tavoliere.getLATO(); j++) {
            valoreAtteso.append("  " + (letter) + " ");
            letter++;
        }
        valoreAtteso.append("\n");
        for (int j = 0; j < tavoliere.getLATO(); j++) {
            valoreAtteso.append("|---");
        }
        valoreAtteso.append("|\n");
        for (int i = 0; i < tavoliere.getLATO(); i++) {
            for (int j = 0; j < tavoliere.getLATO(); j++) {
                if (tavoliere.getTavoliere()[i][j].isPedinapresente()) {
                    valoreAtteso.append("|" + tavoliere.getTavoliere()[i][j].getPedina().toString());
                } else {
                    boolean colorato = false;
                    if (i == INDICEZERO && j == INDICECINQUE) {
                        valoreAtteso.append("|" + "\033[48;5;226m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICEUNO && j == INDICECINQUE) {
                        valoreAtteso.append("|" + "\033[48;5;226m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICEUNO && j == INDICESEI) {
                        valoreAtteso.append("|" + "\033[48;5;226m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICEZERO && j == INDICEQUATTRO) {
                        valoreAtteso.append("|" + "\033[48;5;208m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICEUNO && j == INDICEQUATTRO) {
                        valoreAtteso.append("|" + "\033[48;5;208m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICEDUE && j == INDICEQUATTRO) {
                        valoreAtteso.append("|" + "\033[48;5;208m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICEDUE && j == INDICECINQUE) {
                        valoreAtteso.append("|" + "\033[48;5;208m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICEDUE && j == INDICESEI) {
                        valoreAtteso.append("|" + "\033[48;5;208m" + "   " + "\033[49m");
                        colorato = true;
                    }

                    if (i == INDICESEI && j == INDICEUNO) {
                        valoreAtteso.append("|" + "\033[48;5;226m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICECINQUE && j == INDICEUNO) {
                        valoreAtteso.append("|" + "\033[48;5;226m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICECINQUE && j == INDICEZERO) {
                        valoreAtteso.append("|" + "\033[48;5;226m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICESEI && j == INDICEDUE) {
                        valoreAtteso.append("|" + "\033[48;5;208m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICECINQUE && j == INDICEDUE) {
                        valoreAtteso.append("|" + "\033[48;5;208m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICEQUATTRO && j == INDICEDUE) {
                        valoreAtteso.append("|" + "\033[48;5;208m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICEQUATTRO && j == INDICEUNO) {
                        valoreAtteso.append("|" + "\033[48;5;208m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (i == INDICEQUATTRO && j == INDICEZERO) {
                        valoreAtteso.append("|" + "\033[48;5;208m" + "   " + "\033[49m");
                        colorato = true;
                    }
                    if (!colorato) {
                        valoreAtteso.append("| " + "  ");
                    }
                }
            }
            valoreAtteso.append("| " + (i + 1) + " \n");
            if (i != (tavoliere.getLATO())) {
                for (int j = 0; j < tavoliere.getLATO(); j++) {
                    valoreAtteso.append("|---");
                }
                valoreAtteso.append("|\n");
            }
        }
        comando.qualimosse(tavoliere, true);
        String valoreEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8);
        assertEquals(valoreAtteso.toString(), valoreEffettivo, "le stringhe devono coincidere.");
    }
    //Test per la funzione confrontacolori(final Colore col1, final String colore2).
    @Test
    @DisplayName("Controlla che la funzione restituisca true se i colori sono uguali.")
    void testConfrontacoloriRosso() {
        assertTrue(comando.confrontacolori(Colore.rosso, "rosso"), "i colori devono essere uguali.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca true se i colori sono uguali.")
    void testConfrontacoloriBlu() {
        assertTrue(comando.confrontacolori(Colore.blu, "blu"), "i colori devono essere uguali.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca false se i colori sono diversi.")
    void testConfrontacoloriDiversi() {
        assertFalse(comando.confrontacolori(Colore.rosso, "blu"), "i colori devono essere diversi.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca false se i valori passati sono invalidi.")
    void testConfrontacolore2Nulli() {
        assertFalse(comando.confrontacolori(Colore.rosso, ""), "un colore nullo non e' valido.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca false se i valori passati sono invalidi.")
    void testConfrontacolore1Nulli() {
        assertFalse(comando.confrontacolori(null, "rosso"), "un colore nullo non e' valido.");
    }
    //Test per la funzione blocca(final String casella, Tavoliere tavolierePartita, final List<String> cronMosse).
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaaggio se non c'è un tavoliere istanziato.")
    void testBloccaTavoliereInesistente() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Digita il comando /gioca prima di personalizzare il tuo tavoliere!";
        List<String> cronMosse = new ArrayList<>();
        comando.setPartitaInCorso(false);
        comando.blocca("a2", tavoliere, cronMosse);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio se si e' nel mezzo di una partita.")
    void testBloccaPartitaInCorso() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Non puoi bloccare una casella a partita già iniziata!";
        List<String> cronMosse = new ArrayList<>();
        cronMosse.add("a1-a3");
        comando.setPartitaInCorso(true);
        comando.blocca("a2", tavoliere, cronMosse);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio se non è stata indicata nessuna casella.")
    void testBloccaCasellaNulla() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Non è stata indicata alcuna casella da bloccare.";
        List<String> cronMosse = new ArrayList<>();
        comando.setPartitaInCorso(true);
        comando.blocca(null, tavoliere, cronMosse);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaaggio se la casella indicata e' piena.")
    void testBloccaCasellaPiena() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Non è possibile bloccare una casella piena.";
        List<String> cronMosse = new ArrayList<>();
        comando.setPartitaInCorso(true);
        tavoliere.getTavoliere()[INDICEZERO][INDICEZERO].setPedinapresente(true);
        comando.blocca("a1", tavoliere, cronMosse);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio se la casella indicata e' gia' bloccata.")
    void testBloccaCasellaBloccata() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Casella già bloccata.";
        List<String> cronMosse = new ArrayList<>();
        comando.setPartitaInCorso(true);
        tavoliere.getTavoliere()[INDICEUNO][INDICEZERO].setBlocked(true);
        comando.blocca("a2", tavoliere, cronMosse);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio se sono gia' state bloccate 9 caselle.")
    void testBloccaMassimoRaggiunto() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "E' possibile bloccare un massimo di 9 caselle per partita.";
        List<String> cronMosse = new ArrayList<>();
        comando.setPartitaInCorso(true);
        tavoliere.setCaselleBloccate(INDICENOVE);
        comando.blocca("a2", tavoliere, cronMosse);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }

    @Test
    @DisplayName("Controlla che la funzione blocchi correttamente la casella"
    + "se non appartiene a nessuna delle due blacklist.")
    void testBloccaNonInBlacklistCasBloccata() {
        List<String> cronMosse = new ArrayList<>();
        comando.setPartitaInCorso(true);
        comando.blocca("d3", tavoliere, cronMosse);
        assertTrue(tavoliere.getTavoliere()[INDICEDUE][INDICETRE].isBlocked(), "la casella e' correttamente bloccata.");
    }
    @Test
    @DisplayName("Controlla che la funzione incrementi correttamente il"
    + "contatore delle caselle bloccate se la casella non appartiene a nessuna delle due blacklist.")
    void testBloccaNonInBlacklistContIncrementato() {
        List<String> cronMosse = new ArrayList<>();
        comando.setPartitaInCorso(true);
        int contprima = tavoliere.getCaselleBloccate();
        comando.blocca("d3", tavoliere, cronMosse);
        int contdopo = tavoliere.getCaselleBloccate();
        assertEquals(contprima, contdopo - 1, "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione richiami correttamente casellaInBlacklist1 se necessario.")
    void testBloccaInBlacklist1() {
        List<String> cronMosse = new ArrayList<>();
        comando.setPartitaInCorso(true);
        comando.blocca("a2", tavoliere, cronMosse);
        assertTrue(comando.isInb1(), "la funzione e' richiamata correttamente.");
    }
    @Test
    @DisplayName("Controlla che la funzione richiami correttamente casellaInBlacklist2 se necessario.")
    void testBloccaInBlacklist2() {
        List<String> cronMosse = new ArrayList<>();
        comando.setPartitaInCorso(true);
        comando.blocca("c1", tavoliere, cronMosse);
        assertTrue(comando.isInb2(), "la funzione e' richiamata correttamente.");
    }
    //Test per casellaInBlacklist1(final Casella casellaDaBloccare, Tavoliere tavolierePartita)
    @Test
    @DisplayName("Controlla che la casella sia in blacklist1a1.")
    void testcasellaInBlacklist1a1() {
        Set<Casella> blacklist1a1 = tavoliere.getBlacklist1a1();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEUNO][INDICEZERO];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        assertTrue(blacklist1a1.contains(casDaBloccare), "blacklist1a1 contiene la casella.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio se il"
    + "contatore di caselle bloccate e' maggiore di 2.")
    void testCasellaInBlacklist1a1ContMaggiore2() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 1.";
        tavoliere.getTavoliere()[INDICEZERO][INDICEUNO].setBlocked(true);
        tavoliere.getTavoliere()[INDICEUNO][INDICEUNO].setBlocked(true);
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEUNO][INDICEZERO];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione blocchi la casella in blacklist1a1 se possibile")
    void testCasellaInBlacklist1a1CasBloccata() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEUNO][INDICEZERO];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        assertTrue(tavoliere.getTavoliere()[INDICEUNO][INDICEZERO].isBlocked(), "la casella e' bloccata.");
    }
    @Test
    @DisplayName("Controlla che la funzione incrementi correttamente il"
    + "contatore delle caselle bloccate se la casella e' in blacklist1a1 e puo' essere bloccata")
    void testCasellaInBlacklist1a1ContIncrementato() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEUNO][INDICEZERO];
        int contaprima = tavoliere.getCaselleBloccate();
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        int contadopo = tavoliere.getCaselleBloccate();
        assertEquals(contaprima, contadopo - 1, "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la casella non sia presente in blacklist1a1")
    void testCasellanoninBlacklist1a1() {
        Set<Casella> blacklist1a1 = tavoliere.getBlacklist1a1();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEDUE][INDICETRE];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        assertFalse(blacklist1a1.contains(casDaBloccare), "blacklist1a1 non contiene la casella.");
    }
    @Test
    @DisplayName("Controlla che la casella sia in blacklist1a7.")
    void testcasellaInBlacklist1a7() {
        Set<Casella> blacklist1a7 = tavoliere.getBlacklist1a7();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICECINQUE][INDICEZERO];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        assertTrue(blacklist1a7.contains(casDaBloccare), "blacklist1a7 contiene la casella.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio se"
    + "il contatore di caselle bloccate e' maggiore di 2.")
    void testCasellaInBlacklist1a7ContMaggiore2() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 1.";
        tavoliere.getTavoliere()[INDICESEI][INDICEUNO].setBlocked(true);
        tavoliere.getTavoliere()[INDICECINQUE][INDICEUNO].setBlocked(true);
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICECINQUE][INDICEZERO];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione blocchi la casella in blacklist1a7 se possibile")
    void testCasellaInBlacklist1a7CasBloccata() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICECINQUE][INDICEZERO];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        assertTrue(tavoliere.getTavoliere()[INDICECINQUE][INDICEZERO].isBlocked(), "la casella e' bloccata.");
    }
    @Test
    @DisplayName("Controlla che la funzione incrementi correttamente il contatore"
    + "delle caselle bloccate se la casella e' in blacklist1a7 e puo' essere bloccata")
    void testCasellaInBlacklist1a7ContIncrementato() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICECINQUE][INDICEZERO];
        int contaprima = tavoliere.getCaselleBloccate();
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        int contadopo = tavoliere.getCaselleBloccate();
        assertEquals(contaprima, contadopo - 1, "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la casella non sia presente in blacklist1a7")
    void testCasellanoninBlacklist1a7() {
        Set<Casella> blacklist1a7 = tavoliere.getBlacklist1a7();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEDUE][INDICETRE];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        assertFalse(blacklist1a7.contains(casDaBloccare), "blacklist1a7 non contiene la casella.");
    }

    @Test
    @DisplayName("Controlla che la casella sia in blacklist1g1.")
    void testcasellaInBlacklist1g1() {
        Set<Casella> blacklist1g1 = tavoliere.getBlacklist1g1();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEUNO][INDICESEI];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        assertTrue(blacklist1g1.contains(casDaBloccare), "blacklist1g1 contiene la casella.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio se il contatore"
    + "di caselle bloccate e' maggiore di 2.")
    void testCasellaInBlacklist1g1ContMaggiore2() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 1.";
        tavoliere.getTavoliere()[INDICEZERO][INDICECINQUE].setBlocked(true);
        tavoliere.getTavoliere()[INDICEUNO][INDICECINQUE].setBlocked(true);
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEUNO][INDICESEI];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione blocchi la casella in blacklist1g1 se possibile")
    void testCasellaInBlacklist1g1CasBloccata() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEUNO][INDICECINQUE];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        assertTrue(tavoliere.getTavoliere()[INDICEUNO][INDICECINQUE].isBlocked(), "la casella e' bloccata.");
    }
    @Test
    @DisplayName("Controlla che la funzione incrementi correttamente il contatore"
    + "delle caselle bloccate se la casella e' in blacklist1g1 e puo' essere bloccata")
    void testCasellaInBlacklist1g1ContIncrementato() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEUNO][INDICECINQUE];
        int contaprima = tavoliere.getCaselleBloccate();
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        int contadopo = tavoliere.getCaselleBloccate();
        assertEquals(contaprima, contadopo - 1, "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la casella non sia presente in blacklist1g1")
    void testCasellanoninBlacklist1g1() {
        Set<Casella> blacklist1g1 = tavoliere.getBlacklist1g1();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEDUE][INDICETRE];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        assertFalse(blacklist1g1.contains(casDaBloccare), "blacklist1g1 non contiene la casella.");
    }

    @Test
    @DisplayName("Controlla che la casella sia in blacklist1g7.")
    void testcasellaInBlacklist1g7() {
        Set<Casella> blacklist1g7 = tavoliere.getBlacklist1g7();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICECINQUE][INDICESEI];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        assertTrue(blacklist1g7.contains(casDaBloccare), "blacklist1g7 contiene la casella.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio se il contatore di"
    + "caselle bloccate e' maggiore di 2.")
    void testCasellaInBlacklist1g7ContMaggiore2() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 1.";
        tavoliere.getTavoliere()[INDICESEI][INDICECINQUE].setBlocked(true);
        tavoliere.getTavoliere()[INDICECINQUE][INDICECINQUE].setBlocked(true);
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICECINQUE][INDICESEI];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione blocchi la casella in blacklist1g7 se possibile")
    void testCasellaInBlacklist1g7CasBloccata() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICECINQUE][INDICESEI];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        assertTrue(tavoliere.getTavoliere()[INDICECINQUE][INDICESEI].isBlocked(), "la casella e' bloccata.");
    }
    @Test
    @DisplayName("Controlla che la funzione incrementi correttamente il contatore"
    + "delle caselle bloccate se la casella e' in blacklist1g7 e puo' essere bloccata")
    void testCasellaInBlacklist1g7ContIncrementato() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICECINQUE][INDICESEI];
        int contaprima = tavoliere.getCaselleBloccate();
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        int contadopo = tavoliere.getCaselleBloccate();
        assertEquals(contaprima, contadopo - 1, "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la casella non sia presente in blacklist1g7")
    void testCasellanoninBlacklist1g7() {
        Set<Casella> blacklist1g7 = tavoliere.getBlacklist1g7();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEDUE][INDICETRE];
        comando.casellaInBlacklist1(casDaBloccare, tavoliere);
        assertFalse(blacklist1g7.contains(casDaBloccare), "blacklist1g7 non contiene la casella.");
    }

    //Test per casellaInBlacklist2(final Casella casellaDaBloccare, Tavoliere tavolierePartita)
    @Test
    @DisplayName("Controlla che la casella sia in blacklist2a1.")
    void testcasellaInBlacklist2a1() {
        Set<Casella> blacklist2a1 = tavoliere.getBlacklist2a1();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEZERO][INDICEDUE];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        assertTrue(blacklist2a1.contains(casDaBloccare), "blacklist2a1 contiene la casella.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio se il contatore"
    + "di caselle bloccate e' maggiore di 2.")
    void testCasellaInBlacklist2a1ContMaggiore2() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 2.";
        tavoliere.getTavoliere()[INDICEUNO][INDICEDUE].setBlocked(true);
        tavoliere.getTavoliere()[INDICEDUE][INDICEDUE].setBlocked(true);
        tavoliere.getTavoliere()[INDICEDUE][INDICEUNO].setBlocked(true);
        tavoliere.getTavoliere()[INDICEDUE][INDICEZERO].setBlocked(true);
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEZERO][INDICEDUE];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione blocchi la casella in blacklist2a1 se possibile")
    void testCasellaInBlacklist2a1CasBloccata() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEZERO][INDICEDUE];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        assertTrue(tavoliere.getTavoliere()[INDICEZERO][INDICEDUE].isBlocked(), "la casella e' bloccata.");
    }
    @Test
    @DisplayName("Controlla che la funzione incrementi correttamente il contatore"
    + "delle caselle bloccate se la casella e' in blacklist2a1 e puo' essere bloccata")
    void testCasellaInBlacklist2a1ContIncrementato() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEZERO][INDICEDUE];
        int contaprima = tavoliere.getCaselleBloccate();
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        int contadopo = tavoliere.getCaselleBloccate();
        assertEquals(contaprima, contadopo - 1, "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la casella non sia presente in blacklist2a1")
    void testCasellanoninBlacklist2a1() {
        Set<Casella> blacklist2a1 = tavoliere.getBlacklist2a1();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEDUE][INDICETRE];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        assertFalse(blacklist2a1.contains(casDaBloccare), "blacklist2a1 non contiene la casella.");
    }
    @Test
    @DisplayName("Controlla che la casella sia in blacklist2a7.")
    void testcasellaInBlacklist2a7() {
        Set<Casella> blacklist2a7 = tavoliere.getBlacklist2a7();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICESEI][INDICEDUE];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        assertTrue(blacklist2a7.contains(casDaBloccare), "blacklist2a7 contiene la casella.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio se il contatore"
    + "di caselle bloccate e' maggiore di 2.")
    void testCasellaInBlacklist2a7ContMaggiore2() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 2.";
        tavoliere.getTavoliere()[INDICECINQUE][INDICEDUE].setBlocked(true);
        tavoliere.getTavoliere()[INDICEQUATTRO][INDICEDUE].setBlocked(true);
        tavoliere.getTavoliere()[INDICEQUATTRO][INDICEUNO].setBlocked(true);
        tavoliere.getTavoliere()[INDICEQUATTRO][INDICEZERO].setBlocked(true);
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICESEI][INDICEDUE];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione blocchi la casella in blacklist2a7 se possibile")
    void testCasellaInBlacklist2a7CasBloccata() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICESEI][INDICEDUE];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        assertTrue(tavoliere.getTavoliere()[INDICESEI][INDICEDUE].isBlocked(), "la casella e' bloccata.");
    }
    @Test
    @DisplayName("Controlla che la funzione incrementi correttamente il contatore"
    + "delle caselle bloccate se la casella e' in blacklist2a7 e puo' essere bloccata")
    void testCasellaInBlacklist2a7ContIncrementato() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICESEI][INDICEDUE];
        int contaprima = tavoliere.getCaselleBloccate();
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        int contadopo = tavoliere.getCaselleBloccate();
        assertEquals(contaprima, contadopo - 1, "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la casella non sia presente in blacklist2a7")
    void testCasellanoninBlacklist2a7() {
        Set<Casella> blacklist2a7 = tavoliere.getBlacklist2a7();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEDUE][INDICETRE];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        assertFalse(blacklist2a7.contains(casDaBloccare), "blacklist2a7 non contiene la casella.");
    }

    @Test
    @DisplayName("Controlla che la casella sia in blacklist2g1.")
    void testcasellaInBlacklist2g1() {
        Set<Casella> blacklist2g1 = tavoliere.getBlacklist2g1();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEZERO][INDICEQUATTRO];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        assertTrue(blacklist2g1.contains(casDaBloccare), "blacklist2g1 contiene la casella.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio se il contatore"
    + "di caselle bloccate e' maggiore di 2.")
    void testCasellaInBlacklist2g1ContMaggiore2() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 2.";
        tavoliere.getTavoliere()[INDICEUNO][INDICEQUATTRO].setBlocked(true);
        tavoliere.getTavoliere()[INDICEDUE][INDICEQUATTRO].setBlocked(true);
        tavoliere.getTavoliere()[INDICEDUE][INDICECINQUE].setBlocked(true);
        tavoliere.getTavoliere()[INDICEDUE][INDICESEI].setBlocked(true);
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEZERO][INDICEQUATTRO];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione blocchi la casella in blacklist2g1 se possibile")
    void testCasellaInBlacklist2g1CasBloccata() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEZERO][INDICEQUATTRO];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        assertTrue(tavoliere.getTavoliere()[INDICEZERO][INDICEQUATTRO].isBlocked(), "la casella e' bloccata.");
    }
    @Test
    @DisplayName("Controlla che la funzione incrementi correttamente il contatore"
    + "delle caselle bloccate se la casella e' in blacklist2g1 e puo' essere bloccata")
    void testCasellaInBlacklist2g1ContIncrementato() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEZERO][INDICEQUATTRO];
        int contaprima = tavoliere.getCaselleBloccate();
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        int contadopo = tavoliere.getCaselleBloccate();
        assertEquals(contaprima, contadopo - 1, "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la casella non sia presente in blacklist2g1")
    void testCasellanoninBlacklist2g1() {
        Set<Casella> blacklist2g1 = tavoliere.getBlacklist2g1();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEDUE][INDICETRE];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        assertFalse(blacklist2g1.contains(casDaBloccare), "blacklist2g1 non contiene la casella.");
    }

    @Test
    @DisplayName("Controlla che la casella sia in blacklist2g7.")
    void testcasellaInBlacklist2g7() {
        Set<Casella> blacklist2g7 = tavoliere.getBlacklist2g7();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICESEI][INDICEQUATTRO];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        assertTrue(blacklist2g7.contains(casDaBloccare), "blacklist2g7 contiene la casella.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca un messaggio se il contatore"
    + "di caselle bloccate e' maggiore di 2.")
    void testCasellaInBlacklist2g7ContMaggiore2() {
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        PrintStream outputOriginale = System.out;
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        String msgAtteso = "Non è possibile bloccare tutte le caselle adiacenti a una pedina a distanza 2.";
        tavoliere.getTavoliere()[INDICECINQUE][INDICEQUATTRO].setBlocked(true);
        tavoliere.getTavoliere()[INDICEQUATTRO][INDICEQUATTRO].setBlocked(true);
        tavoliere.getTavoliere()[INDICEQUATTRO][INDICECINQUE].setBlocked(true);
        tavoliere.getTavoliere()[INDICEQUATTRO][INDICESEI].setBlocked(true);
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICESEI][INDICEQUATTRO];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        System.setOut(outputOriginale);
        String messaggioAtteso = msgAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo, "le due stringhe devono corrispondere");
    }
    @Test
    @DisplayName("Controlla che la funzione blocchi la casella in blacklist2g7 se possibile")
    void testCasellaInBlacklist2g7CasBloccata() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICESEI][INDICEQUATTRO];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        assertTrue(tavoliere.getTavoliere()[INDICESEI][INDICEQUATTRO].isBlocked(), "la casella e' bloccata.");
    }
    @Test
    @DisplayName("Controlla che la funzione incrementi correttamente il contatore"
    + "delle caselle bloccate se la casella e' in blacklist2g7 e puo' essere bloccata")
    void testCasellaInBlacklist2g7ContIncrementato() {
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICESEI][INDICEQUATTRO];
        int contaprima = tavoliere.getCaselleBloccate();
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        int contadopo = tavoliere.getCaselleBloccate();
        assertEquals(contaprima, contadopo - 1, "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la casella non sia presente in blacklist2g7")
    void testCasellanoninBlacklist2g7() {
        Set<Casella> blacklist2g7 = tavoliere.getBlacklist2g7();
        Casella casDaBloccare = tavoliere.getTavoliere()[INDICEDUE][INDICETRE];
        comando.casellainBlacklist2(casDaBloccare, tavoliere);
        assertFalse(blacklist2g7.contains(casDaBloccare), "blacklist2g7 non contiene la casella.");
    }
    //Test per la funzione colonnaDaBloccare(final String casella).
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testCasellaDaBloccareA() {
        assertEquals(INDICEZERO, comando.colonnaDaBloccare("a1"), "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testCasellaDaBloccareB() {
        assertEquals(INDICEUNO, comando.colonnaDaBloccare("b1"), "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testCasellaDaBloccareC() {
        assertEquals(INDICEDUE, comando.colonnaDaBloccare("c1"), "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testCasellaDaBloccareD() {
        assertEquals(INDICETRE, comando.colonnaDaBloccare("d1"), "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testCasellaDaBloccareE() {
        assertEquals(INDICEQUATTRO, comando.colonnaDaBloccare("e1"), "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testCasellaDaBloccareF() {
        assertEquals(INDICECINQUE, comando.colonnaDaBloccare("f1"), "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testCasellaDaBloccareG() {
        assertEquals(INDICESEI, comando.colonnaDaBloccare("g1"), "i valori devono coincidere.");
    }
    //Test per la funzione rigaDaBloccare(final String casella).
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testRigaDaBloccare1() {
        assertEquals(INDICEZERO, comando.rigaDaBloccare("a1"), "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testRigaDaBloccare2() {
        assertEquals(INDICEUNO, comando.rigaDaBloccare("a2"), "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testRigaDaBloccare3() {
        assertEquals(INDICEDUE, comando.rigaDaBloccare("a3"), "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testRigaDaBloccare4() {
        assertEquals(INDICETRE, comando.rigaDaBloccare("a4"), "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testRigaDaBloccare5() {
        assertEquals(INDICEQUATTRO, comando.rigaDaBloccare("a5"), "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testRigaDaBloccare6() {
        assertEquals(INDICECINQUE, comando.rigaDaBloccare("a6"), "i valori devono coincidere.");
    }
    @Test
    @DisplayName("Controlla che la funzione restituisca il valore corretto in base all'input.")
    void testRigaDaBloccare7() {
        assertEquals(INDICESEI, comando.rigaDaBloccare("a7"), "i valori devono coincidere.");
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
        ListaComandi comandoHelp = new ListaComandi();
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
        ListaComandi comandotempoTras = new ListaComandi();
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

    //Test sulla funzione abbandona
    @Test
    @DisplayName("Controlla che il messaggio di nessuna partita in corso venga stampato correttamente")
    void testNessunaPartitaInCorso() {
        Scanner scan = new Scanner("Yes\n");
        comando.setPartitaInCorso(false);

        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));

        comando.abbandona(tavoliere, false, scan);

        String messaggioAtteso = "Nessuna partita in corso";
        messaggioAtteso = messaggioAtteso.replace("\r\n", "\n").trim();
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();

        assertEquals(messaggioAtteso, messaggioEffettivo,
        "le due stringhe devono corrispondere.");
    }

    @Test
    @DisplayName("Controlla che il messaggio di nessuna partita in corso venga stampato correttamente")
    void testAbbandonaRifiutato() {
            Scanner scan = new Scanner("No\n");
            comando.setPartitaInCorso(true);

            ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
            System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));

            comando.abbandona(tavoliere, true, scan);

            String messaggioAtteso = "Giocatore rosso, vuoi abbandonare la partita? Ritorno alla partita in corso...";
            messaggioAtteso = messaggioAtteso.replace("\r\n", "\n").trim();

            String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8);
            String[] fraseIntera = messaggioEffettivo.split("\n");
            String dividiFrase = fraseIntera[fraseIntera.length - 1].trim();

        assertEquals(messaggioAtteso, dividiFrase,
        "le due stringhe devono corrispondere.");
    }

    @Test
    @DisplayName("Controllo che il messaggio di nessuna partita in corso venga stampato correttamente")
    void testAbbandonaAccettato() {
        Scanner scan = new Scanner("Si\n");
        comando.setPartitaInCorso(true);

        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));

        comando.abbandona(tavoliere, true, scan);

        String messaggioAtteso = "Giocatore rosso, vuoi abbandonare la partita? Hai abbandonato la partita";
        messaggioAtteso = messaggioAtteso.replace("\r\n", "\n").trim();

        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8);
        String[] fraseIntera = messaggioEffettivo.split("\n");
        String dividiFrase = fraseIntera[fraseIntera.length - INDICEQUATTRO].trim();

        assertEquals(messaggioAtteso, dividiFrase,
        "le due stringhe devono corrispondere.");
    }

    @Test
    @DisplayName("Controlla che le pedine siano contate correttamente")
    void testConteggioPedine() {
        String coloreGiocatore = "rosso";
        comando.gioca(tavoliere);
        int contatore = 0;
        Scanner scan = new Scanner("yes");
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));

        String messaggioAtteso = " ";

                for (int i = 0; i < (tavoliere.getLATO()); i++) {
                    for (int j = 0; j < (tavoliere.getLATO()); j++) {
                        if (tavoliere.getTavoliere()[i][j].isPedinapresente()) {
                            String colorePedina = tavoliere.getTavoliere()[i][j].getPedina().getColore();
                            if (!(coloreGiocatore == colorePedina)) {
                            contatore++;
                            }
                        }
                    }
                }

        messaggioAtteso = "Il risultato è di: " + contatore + " pedine a 0.";

        comando.abbandona(tavoliere, true, scan);

        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8);
        String[] fraseIntera = messaggioEffettivo.split("\n");
        String dividiFrase = fraseIntera[fraseIntera.length - 1].trim();

        assertEquals(messaggioAtteso, dividiFrase,
        "le stringhe devono coincidere");
    }

    //Test sulla funzione tavoliereAttuale
    @Test
    @DisplayName("Controlla che il tavoliere con le pedine iniziali venga stampato correttamente.")
    void testTavolierePedineIniziali() {
        comando.gioca(tavoliere);
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        StringBuilder stampaLocale = new StringBuilder();
        char letter = 'a';

        for (int j = 0; j < tavoliere.getLATO(); j++) {
            stampaLocale.append("  " + (letter) + " ");
            letter++;
        }
        stampaLocale.append("\n");

        for (int j = 0; j < tavoliere.getLATO(); j++) {
            stampaLocale.append("|---");
        }
        stampaLocale.append("|\n");

         for (int i = 0; i < tavoliere.getLATO(); i++) {
            for (int j = 0; j < tavoliere.getLATO(); j++) {
                        if (!tavoliere.getTavoliere()[i][j].isPedinapresente()) {
                            if (tavoliere.getTavoliere()[i][j].isBlocked()) {
                                stampaLocale.append("|" + "\033[48;5;243m" + "   " + "\033[49m");
                            } else {
                                stampaLocale.append("| " + "  ");
                            }
                        } else {
                            stampaLocale.append("|" + tavoliere.getTavoliere()[i][j].getPedina().toString());
                        }
                    }
                    stampaLocale.append("| " + (i + 1) + " \n");
            if (i != (tavoliere.getLATO())) {
                  for (int j = 0; j < tavoliere.getLATO(); j++) {
                    stampaLocale.append("|---");
                  }
                  stampaLocale.append("|\n");
            }
        }
        String messaggioAtteso = stampaLocale.toString();
        messaggioAtteso = messaggioAtteso.replace("\r\n", "\n").trim();
        comando.tavoliereAttuale(tavoliere);
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8);
        messaggioEffettivo = messaggioEffettivo.replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo,
        "le stringhe devono coincidere");
    }

    @Test
    @DisplayName("Controlla che il tavoliere con alcune pedine casuali venga stampato correttamente.")
    void testTavolierePedineCasuali() {
        comando.gioca(tavoliere);
        ByteArrayOutputStream contenutoDiStampa = new ByteArrayOutputStream();
        System.setOut(new PrintStream(contenutoDiStampa, true, StandardCharsets.UTF_8));
        StringBuilder stampaLocale = new StringBuilder();
        char letter = 'a';
        Boolean isRosso = true;
        tavoliere.getTavoliere()[INDICEQUATTRO][INDICECINQUE].setPedinapresente(true);
        tavoliere.getTavoliere()[INDICEQUATTRO][INDICECINQUE].setPedina(isRosso);
        tavoliere.getTavoliere()[INDICEDUE][INDICETRE].setPedinapresente(true);
        tavoliere.getTavoliere()[INDICEDUE][INDICETRE].setPedina(!isRosso);
        tavoliere.getTavoliere()[INDICEZERO][INDICEQUATTRO].setPedinapresente(true);
        tavoliere.getTavoliere()[INDICEZERO][INDICEQUATTRO].setPedina(!isRosso);
        for (int j = 0; j < tavoliere.getLATO(); j++) {
            stampaLocale.append("  " + (letter) + " ");
            letter++;
        }
        stampaLocale.append("\n");

        for (int j = 0; j < tavoliere.getLATO(); j++) {
            stampaLocale.append("|---");
        }
        stampaLocale.append("|\n");

         for (int i = 0; i < tavoliere.getLATO(); i++) {
            for (int j = 0; j < tavoliere.getLATO(); j++) {
                        if (!tavoliere.getTavoliere()[i][j].isPedinapresente()) {
                            if (tavoliere.getTavoliere()[i][j].isBlocked()) {
                                stampaLocale.append("|" + "\033[48;5;243m" + "   " + "\033[49m");
                            } else {
                                stampaLocale.append("| " + "  ");
                            }
                        } else {
                            stampaLocale.append("|" + tavoliere.getTavoliere()[i][j].getPedina().toString());
                        }
                    }
                    stampaLocale.append("| " + (i + 1) + " \n");
            if (i != (tavoliere.getLATO())) {
                  for (int j = 0; j < tavoliere.getLATO(); j++) {
                    stampaLocale.append("|---");
                  }
                  stampaLocale.append("|\n");
            }
        }
        String messaggioAtteso = stampaLocale.toString();
        messaggioAtteso = messaggioAtteso.replace("\r\n", "\n").trim();
        comando.tavoliereAttuale(tavoliere);
        String messaggioEffettivo = contenutoDiStampa.toString(StandardCharsets.UTF_8);
        messaggioEffettivo = messaggioEffettivo.replace("\r\n", "\n").trim();
        assertEquals(messaggioAtteso, messaggioEffettivo,
        "le stringhe devono coincidere");
    }

    //Test per la funzione cattura
    @Test
    @DisplayName("Controlla che la cattura avvenga effettivamente dopo una mossa (test: Spostamento)")
    void testCattura() {
        comando.gioca(tavoliere);
        int[] indiciCaselle = {INDICESEI, INDICEZERO, INDICEQUATTRO, INDICEZERO};
        tavoliere.getTavoliere()[INDICEZERO][INDICETRE].setPedina(false);
        tavoliere.getTavoliere()[INDICEZERO][INDICETRE].setPedinapresente(true);
        mossa.spostamento(indiciCaselle, tavoliere, true);
        comando.cattura(tavoliere, true, indiciCaselle);
        assertEquals("rosso", tavoliere.getTavoliere()[INDICEZERO][INDICETRE].getPedina().getColore(),
        "le stringhe devono coincidere");
    }
}
