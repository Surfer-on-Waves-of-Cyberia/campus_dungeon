package de.hsfulda.campusdungeon.core;

import java.util.List;
import javax.swing.JTextArea;

/**
 * Grafische Implementierung des OutputRenderers für eine Swing-Oberfläche.
 */
public class GuiOutputRenderer implements OutputRenderer {

    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final String SUCCESS_PREFIX = "[SUCCESS] ";
    private static final String WARNING_PREFIX = "[WARNING] ";

    private static final String INVENTORY_TITLE = "Inventory:";
    private static final String EMPTY_INVENTORY_MESSAGE =
            "Inventory is empty.";
    private static final String EXITS_TITLE = "Exits:";

    private static final String SEPARATOR =
            "------------------------------";

    private final JTextArea outputArea;

    public GuiOutputRenderer(JTextArea outputArea) {
        this.outputArea = outputArea;
    }

    @Override
    public void showMessage(String text) {
        appendLine(text);
    }

    @Override
    public void showLocation(
            String name,
            String description,
            List<String> exits) {
        appendLine(name);
        appendLine(description);
        appendLine(EXITS_TITLE);
        appendNumberedList(exits);
    }

    @Override
    public void showDialog(
            String npcName,
            String text,
            List<String> options) {
        appendLine(npcName);
        appendLine(text);
        appendNumberedList(options);
    }

    @Override
    public void showInventory(List<String> itemNames) {
        if (itemNames.isEmpty()) {
            appendLine(EMPTY_INVENTORY_MESSAGE);
            return;
        }

        appendLine(INVENTORY_TITLE);
        appendNumberedList(itemNames);
    }

    @Override
    public void showError(String text) {
        appendPrefixedLine(ERROR_PREFIX, text);
    }

    @Override
    public void showSuccess(String text) {
        appendPrefixedLine(SUCCESS_PREFIX, text);
    }

    @Override
    public void showWarning(String text) {
        appendPrefixedLine(WARNING_PREFIX, text);
    }

    @Override
    public void showSeparator() {
        appendLine(SEPARATOR);
    }

    @Override
    public void showHeader(String text) {
        appendLine(RendererTextFormatter.formatHeader(text));
    }

    @Override
    public void showEmptyLine() {
        appendLine("");
    }
    
    @Override
    public void showGameStatus(
            int week,
            int stressLevel,
            String location) {
        appendLine(RendererTextFormatter.formatWeek(week));
        appendLine(RendererTextFormatter.formatStress(stressLevel));
        appendLine(RendererTextFormatter.formatLocation(location));
    }

    public void clearOutput() {
        outputArea.setText("");
    }

    @Override
    public void showProgress(
            String label,
            int current,
            int maximum) {
    appendLine(
            RendererTextFormatter.formatProgress(
                    label,
                    current,
                    maximum));
    }
    
    @Override
    public void showProgressPercentage(
            String label,
            int current,
            int maximum) {

    appendLine(
            RendererTextFormatter.formatProgressPercentage(
                    label,
                    current,
                    maximum));
    }

    @Override
    public void showProgressBar(
            String label,
            int current,
            int maximum) {

    appendLine(
            RendererTextFormatter.formatProgressBar(
                    label,
                    current,
                    maximum));
        }

    private void appendPrefixedLine(
            String prefix,
            String text) {
        appendLine(
                RendererTextFormatter.formatPrefixedText(
                        prefix,
                        text));
    }

    private void appendNumberedList(List<String> entries) {
        for (int index = 0; index < entries.size(); index++) {
            appendLine(
                    RendererTextFormatter.formatNumberedEntry(
                            index,
                            entries.get(index)));
        }
    }

    private void appendLine(String text) {
        outputArea.append(text);
        outputArea.append(System.lineSeparator());
        outputArea.setCaretPosition(outputArea.getDocument().getLength());
    }
}