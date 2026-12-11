package de.hsfulda.campusdungeon.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ConsoleOutputRendererTest {

    private PrintStream originalOutput;
    private ConsoleOutputRenderer renderer;

    @BeforeEach
    void setUpRendererAndOutput() {
        originalOutput = System.out;
        renderer = new ConsoleOutputRenderer();
    }

    @AfterEach
    void restoreOriginalOutput() {
        System.setOut(originalOutput);
    }

    @Test
    void showMessagePrintsCorrectMessage() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showMessage("Hallo");

        assertEquals(
                "Hallo" + System.lineSeparator(),
                output.toString());
    }

    @Test
    void showLocationPrintsCorrectLocationData() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showLocation(
                "Selbstlernzentrum (SLZ)",
                "Lernort für die Einsamsten",
                List.of(
                        "Informatik-Gebäude",
                        "Mensa",
                        "Studienbüre"));

        String result = output.toString();

        assertTrue(result.contains("Selbstlernzentrum (SLZ)"));
        assertTrue(result.contains("Lernort für die Einsamsten"));
        assertTrue(result.contains("0) Informatik-Gebäude"));
        assertTrue(result.contains("1) Mensa"));
        assertTrue(result.contains("2) Studienbüre"));
    }

    @Test
    void showDialogPrintsCorrectDialogData() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showDialog(
                "Max Mustermann",
                "Bist du bereit zur Klausur?",
                List.of("Ja", "Nein"));

        String result = output.toString();

        assertTrue(result.contains("Max Mustermann"));
        assertTrue(result.contains("Bist du bereit zur Klausur?"));
        assertTrue(result.contains("0) Ja"));
        assertTrue(result.contains("1) Nein"));
    }

    @Test
    void showInventoryPrintsEmptyInventoryMessage() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showInventory(List.of());

        assertTrue(
                output.toString().contains("Inventory is empty."));
    }

    @Test
    void showInventoryPrintsCorrectItems() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showInventory(
                List.of("Apfel", "Spickzettel", "Handy"));

        String result = output.toString();

        assertTrue(result.contains("Inventory:"));
        assertTrue(result.contains("0) Apfel"));
        assertTrue(result.contains("1) Spickzettel"));
        assertTrue(result.contains("2) Handy"));
    }

    @Test
    void showErrorPrintsErrorPrefixAndMessage() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showError("Inventar ist voll.");

        assertEquals(
                "[ERROR] Inventar ist voll." + System.lineSeparator(),
                output.toString());
    }

    @Test
    void showSuccessPrintsSuccessPrefixAndMessage() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showSuccess("Prüfung bestanden.");

        assertEquals(
                "[SUCCESS] Prüfung bestanden." + System.lineSeparator(),
                output.toString());
    }

    @Test
    void showWarningPrintsWarningPrefixAndMessage() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showWarning("Stresslevel kritisch.");

        assertEquals(
                "[WARNING] Stresslevel kritisch." + System.lineSeparator(),
                output.toString());
    }

    @Test
    void showSeparatorPrintsSeparatorLine() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showSeparator();

        assertEquals(
                "------------------------------" + System.lineSeparator(),
                output.toString());
    }

    @Test
    void showHeaderPrintsFormattedHeader() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showHeader("Inventar");

        assertEquals(
                "=== Inventar ===" + System.lineSeparator(),
                output.toString());
    }

    @Test
    void showEmptyLinePrintsSingleLineSeparator() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showEmptyLine();

        assertEquals(
                System.lineSeparator(),
                output.toString());
    }
    
    @Test
    void showGameStatusPrintsWeekStressAndLocation() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showGameStatus(4, 65, "Mensa");

        String result = output.toString();

        assertTrue(result.contains("Week: 4"));
        assertTrue(result.contains("Stress: 65"));
        assertTrue(result.contains("Location: Mensa"));
    }

    @Test
    void showProgressPrintsProgressInformation() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showProgress(
                "Semesterfortschritt",
                4,
                14);

        assertEquals(
                "Semesterfortschritt: 4/14"
                        + System.lineSeparator(),
                output.toString());
    }

    @Test
    void showProgressPercentagePrintsProgressAndPercentage() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showProgressPercentage(
                "Semesterfortschritt",
                4,
                14);

        assertEquals(
                "Semesterfortschritt: 4/14 (28%)"
                        + System.lineSeparator(),
                output.toString());
    }

    @Test
    void showProgressBarPrintsProgressBar() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showProgressBar(
                "Semesterfortschritt",
                4,
                14);

        assertEquals(
                "Semesterfortschritt: [##--------]"
                        + System.lineSeparator(),
                output.toString());
    }

    @Test
    void showKeyValuePrintsKeyAndValue() {
        ByteArrayOutputStream output = redirectSystemOut();

        renderer.showKeyValue("Semester", "4");

        assertEquals(
                "Semester: 4" + System.lineSeparator(),
                output.toString());
    }

    private ByteArrayOutputStream redirectSystemOut() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        return output;
    }
}
