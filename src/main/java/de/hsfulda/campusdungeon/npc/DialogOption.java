package de.hsfulda.campusdungeon.npc;

/**
 * Eine auswählbare Spielerantwort und ihre Auswirkung auf einen NPC.
 */
public record DialogOption(String text, int moodEffect, DialogNode nextNode) {

    /** Erzeugt eine Antwort, die den Dialog nach der Auswahl direkt beendet. */
    public DialogOption(String text, int moodEffect) {
        this(text, moodEffect, null);
    }

    public DialogOption {
        text = NpcValidation.requireText(text, "Option text must not be empty.");
    }

    /** Wendet ausschließlich die Stimmungsauswirkung dieser Antwort an. */
    public void applyTo(Npc npc) {
        NpcValidation.requireNonNull(npc, "NPC must not be null.");
        npc.changeMood(moodEffect);
    }

    /** Gibt an, ob die Antwort keinen Folgeknoten besitzt. */
    public boolean endsDialog() {
        return nextNode == null;
    }
}
