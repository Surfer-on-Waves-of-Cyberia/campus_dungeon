package de.hsfulda.campusdungeon.npc;

/**
 * Verwaltet den aktuellen Knoten während eines Dialogs.
 */
public class DialogTree {

    private final DialogNode startNode;
    private DialogNode currentNode;

    public DialogTree(DialogNode startNode) {
        this.startNode = NpcValidation.requireNonNull(startNode, "Start node must not be null.");
        this.currentNode = startNode;
    }

    public DialogNode getCurrentNode() {
        return currentNode;
    }

    /**
     * Wendet eine nummerierte Antwort auf den NPC an und wechselt zum
     * zugehörigen Folgeknoten.
     *
     * @param optionIndex nullbasierter Index der Antwort
     * @param npc NPC, dessen Stimmung verändert wird
     */
    public void chooseOption(int optionIndex, Npc npc) {
        ensureDialogIsActive();
        DialogOption selectedOption = getOption(optionIndex);
        selectedOption.applyTo(npc);
        currentNode = selectedOption.nextNode();
    }

    public boolean isFinished() {
        return currentNode == null;
    }

    /** Setzt einen bereits verwendeten Dialog auf seinen Startknoten zurück. */
    public void restart() {
        currentNode = startNode;
    }

    private void ensureDialogIsActive() {
        if (isFinished()) {
            throw new IllegalStateException("Dialog has already finished.");
        }
    }

    private DialogOption getOption(int optionIndex) {
        if (optionIndex < 0 || optionIndex >= currentNode.getOptions().size()) {
            throw new IllegalArgumentException("Unknown dialog option: " + optionIndex);
        }
        return currentNode.getOptions().get(optionIndex);
    }
}
