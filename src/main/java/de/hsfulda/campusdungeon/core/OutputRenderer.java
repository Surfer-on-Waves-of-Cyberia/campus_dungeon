package de.hsfulda.campusdungeon.core;

import java.util.List;

/**
 * Abstrahiert die Ausgabe an den Spieler, damit die Implementierung
 * (Konsole, spaeter evtl. GUI) austauschbar bleibt.
 */
public interface OutputRenderer {
    void showMessage(String text);
    void showLocation(String name, String description, List<String> exits);
    void showDialog(String npcName, String text, List<String> options);
    void showInventory(List<String> itemNames);

    void showError(String text);
    void showSuccess(String text);
    void showWarning(String text);
    void showSeparator();
    void showHeader(String text);
    void showEmptyLine();
    void showGameStatus(int week, int stressLevel, String location);
    void showProgress(String label, int current, int maximum);
    void showProgressPercentage(
        String label,
        int current,
        int maximum);
    void showProgressBar(
        String label,
        int current,
        int maximum);
    default void showKeyValue(String key, String value) {
        showMessage(RendererTextFormatter.formatKeyValue(key, value));
    }
}