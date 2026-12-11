package de.hsfulda.campusdungeon.npc;

/**
 * Reaktionstexte eines NPCs abhängig von seiner aktuellen Stimmung.
 */
public record NpcReaction(String calmedText, String angryText) {

    public NpcReaction {
        calmedText = NpcValidation.requireText(calmedText, "Calmed reaction must not be empty.");
        angryText = NpcValidation.requireText(angryText, "Angry reaction must not be empty.");
    }

    public String getTextFor(Npc npc) {
        NpcValidation.requireNonNull(npc, "NPC must not be null.");
        return npc.isCalmed() ? calmedText : angryText;
    }
}
