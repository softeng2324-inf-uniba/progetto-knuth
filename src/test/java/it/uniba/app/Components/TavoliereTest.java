package it.uniba.app.Components;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Classe di test per le funzioni relative alla classe Tavoliere.
 */
class TavoliereTest {
    private Tavoliere tavoliere = new Tavoliere();

    @Test
    @DisplayName("Controlla che il tavoliere vuoto sia restituito correttamente.")
    void testTavoliereVuoto() {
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
                valoreAtteso.append("| " + "  ");
            }
            valoreAtteso.append("| " + (i + 1) + " \n");
            if (i != (tavoliere.getLATO())) {
                for (int j = 0; j < tavoliere.getLATO(); j++) {
                    valoreAtteso.append("|---");
                }
                valoreAtteso.append("|\n");
            }
        }

                tavoliere.tavoliereVuoto();

                assertEquals(valoreAtteso.toString(), contenutoDiStampa.toString(StandardCharsets.UTF_8),
                "le stringhe devono coincidere.");
            }
    }

