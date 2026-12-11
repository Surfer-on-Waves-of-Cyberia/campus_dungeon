package de.hsfulda.campusdungeon.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import javax.swing.JTextArea;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GuiOutputRendererTest {

    private JTextArea textArea;
    private GuiOutputRenderer renderer;

    @BeforeEach
    void setUpRenderer() {
        textArea = new JTextArea();
        renderer = new GuiOutputRenderer(textArea);
    }

    @Test
    void showMessageAppendsTextToTextArea() {
        renderer.showMessage("Hallo Campus Dungeon");

        assertTrue(
                textArea.getText().contains("Hallo Campus Dungeon"));
    }

    @Test
    void statusMessagesAppendCorrectPrefixesToTextArea() {
        renderer.showError("Inventar ist voll.");
        renderer.showSuccess("Prüfung bestanden.");
        renderer.showWarning("Stresslevel kritisch.");

        String expectedOutput =
                "[ERROR] Inventar ist voll." + System.lineSeparator()
                + "[SUCCESS] Prüfung bestanden." + System.lineSeparator()
                + "[WARNING] Stresslevel kritisch." + System.lineSeparator();

        assertEquals(expectedOutput, textArea.getText());
    }

    @Test
    void showSeparatorAppendsSeparatorLineToTextArea() {
        renderer.showSeparator();

        assertEquals(
                "------------------------------" + System.lineSeparator(),
                textArea.getText());
    }

    @Test
    void clearOutputRemovesAllTextFromTextArea() {
        renderer.showMessage("Diese Ausgabe soll verschwinden.");
        renderer.clearOutput();

        assertEquals("", textArea.getText());
    }

    @Test
    void showHeaderAppendsFormattedHeaderToTextArea() {
        renderer.showHeader("Inventar");

        assertEquals(
                "=== Inventar ===" + System.lineSeparator(),
                textArea.getText());
    }

    @Test
    void showEmptyLineAppendsSingleLineSeparatorToTextArea() {
        renderer.showEmptyLine();

        assertEquals(
                System.lineSeparator(),
                textArea.getText());
    }

    @Test
    void showGameStatusAppendsWeekStressAndLocationToTextArea() {
        renderer.showGameStatus(4, 65, "Mensa");

        String expectedOutput =
                "Week: 4" + System.lineSeparator()
                + "Stress: 65" + System.lineSeparator()
                + "Location: Mensa" + System.lineSeparator();

        assertEquals(expectedOutput, textArea.getText());
    }

    @Test
    void showProgressAppendsProgressInformationToTextArea() {
        renderer.showProgress(
                "Semesterfortschritt",
                4,
                14);

        assertEquals(
                "Semesterfortschritt: 4/14"
                        + System.lineSeparator(),
                textArea.getText());
    }

    @Test
    void showProgressPercentageAppendsProgressAndPercentageToTextArea() {
        renderer.showProgressPercentage(
                "Semesterfortschritt",
                4,
                14);

        assertEquals(
                "Semesterfortschritt: 4/14 (28%)"
                        + System.lineSeparator(),
                textArea.getText());
    }

    @Test
    void showMessageMovesCaretToEndOfTextArea() {
        renderer.showMessage("Hallo Campus Dungeon");

        assertEquals(
                textArea.getDocument().getLength(),
                textArea.getCaretPosition());
    }

    @Test
    void showProgressBarAppendsProgressBarToTextArea() {
        renderer.showProgressBar(
                "Semesterfortschritt",
                4,
                14);

        assertEquals(
                "Semesterfortschritt: [##--------]"
                        + System.lineSeparator(),
                textArea.getText());
    }

    @Test
    void showKeyValueAppendsKeyAndValueToTextArea() {
        renderer.showKeyValue("Semester", "4");

        assertEquals(
                    "Semester: 4" + System.lineSeparator(),
                    textArea.getText());
    }


}