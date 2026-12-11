package de.hsfulda.campusdungeon.npc;

import de.hsfulda.campusdungeon.core.OutputRenderer;

/**
 * Steuert die Darstellung und Auswahl eines laufenden NPC-Dialogs.
 */
public class DialogController {

    private final OutputRenderer renderer;
    private NpcEncounter activeEncounter;

    public DialogController(OutputRenderer renderer) {
        this.renderer = NpcValidation.requireNonNull(renderer, "Renderer must not be null.");
    }

    /** Startet die Begegnung neu und zeigt den ersten Dialogknoten an. */
    public void start(NpcEncounter encounter) {
        activeEncounter = NpcValidation.requireNonNull(encounter, "Encounter must not be null.");
        activeEncounter.dialog().restart();
        showCurrentNode();
    }

    /**
     * Verarbeitet eine Antwort, zeigt die NPC-Reaktion und gegebenenfalls den
     * nächsten Dialogknoten an.
     */
    public void chooseOption(int optionIndex) {
        ensureDialogIsActive();

        String reaction = activeEncounter.chooseOption(optionIndex);
        renderer.showMessage(reaction);

        if (activeEncounter.dialog().isFinished()) {
            activeEncounter = null;
            return;
        }
        showCurrentNode();
        if (activeEncounter.dialog().getCurrentNode().isEnd()) {
            activeEncounter = null;
        }
    }

    /** Gibt an, ob der Controller aktuell weitere Antworten akzeptiert. */
    public boolean isDialogActive() {
        return activeEncounter != null;
    }

    private void showCurrentNode() {
        DialogNode node = activeEncounter.dialog().getCurrentNode();
        renderer.showDialog(activeEncounter.npc().getName(), node.getText(), node.getOptionTexts());
    }

    private void ensureDialogIsActive() {
        if (!isDialogActive()) {
            throw new IllegalStateException("No dialog is active.");
        }
    }
}
