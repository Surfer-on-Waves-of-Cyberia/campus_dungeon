package de.hsfulda.campusdungeon.core;

import java.util.List;

/**
 * Konsoleausgabe (Implementierung von OutputRenderer)
 */
public class ConsoleOutputRenderer implements OutputRenderer {

    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final String SUCCESS_PREFIX = "[SUCCESS] ";
    private static final String WARNING_PREFIX = "[WARNING] ";
    private static final String SEPARATOR = "------------------------------";
 

    @Override
    public void showMessage(String text) {
        System.out.println(text);
    }

    @Override
    public void showLocation(
            String name,
            String description,
            List<String> exits) {
        System.out.println(name);
        System.out.println(description);
        System.out.println("Exits:");

        printNumberedList(exits);
    }

    @Override
    public void showDialog(
            String npcName,
            String text,
            List<String> options) {
        System.out.println(npcName);
        System.out.println(text);

        printNumberedList(options);
    }

    @Override
    public void showInventory(List<String> itemNames) {
        if (itemNames.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.println("Inventory:");

        printNumberedList(itemNames);
    }

    @Override
    public void showError(String text) {
        printPrefixedMessage(ERROR_PREFIX, text);
    }

    @Override
    public void showSuccess(String text) {
        printPrefixedMessage(SUCCESS_PREFIX, text);
    }

    @Override
    public void showWarning(String text) {
        printPrefixedMessage(WARNING_PREFIX, text);
    }

    @Override
    public void showSeparator() {
        System.out.println(SEPARATOR);
    }

    @Override
    public void showHeader(String text) {
        System.out.println(RendererTextFormatter.formatHeader(text));
    }

    @Override
    public void showEmptyLine() {
        System.out.println();
    }

    @Override
    public void showGameStatus(
            int week,
            int stressLevel,
            String location) {
        System.out.println(RendererTextFormatter.formatWeek(week));
        System.out.println(RendererTextFormatter.formatStress(stressLevel));
        System.out.println(RendererTextFormatter.formatLocation(location));
    }

    @Override
    public void showProgress(
            String label,
            int current,
            int maximum) {
    System.out.println(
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

    System.out.println(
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

    System.out.println(
            RendererTextFormatter.formatProgressBar(
                    label,
                    current,
                    maximum));
        }

    private void printPrefixedMessage(
            String prefix,
            String text) {
        System.out.println(
                RendererTextFormatter.formatPrefixedText(
                        prefix,
                        text));
    }

    private void printNumberedList(List<String> list) {
        for (int index = 0; index < list.size(); index++) {
            System.out.println(
                    RendererTextFormatter.formatNumberedEntry(
                            index,
                            list.get(index)));
        }
    }
}