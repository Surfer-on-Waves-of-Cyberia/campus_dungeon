package de.hsfulda.campusdungeon.npc;

/**
 * Bündelt einen NPC mit seinem Dialog und seinen Reaktionstexten.
 */
public record NpcEncounter(Npc npc, DialogTree dialog, NpcReaction reaction) {

    public NpcEncounter {
        npc = NpcValidation.requireNonNull(npc, "NPC must not be null.");
        dialog = NpcValidation.requireNonNull(dialog, "Dialog must not be null.");
        reaction = NpcValidation.requireNonNull(reaction, "Reaction must not be null.");
    }

    /**
     * Führt eine Dialogentscheidung aus und liefert die zur neuen Stimmung
     * passende Reaktion des NPCs.
     */
    public String chooseOption(int optionIndex) {
        dialog.chooseOption(optionIndex, npc);
        return reaction.getTextFor(npc);
    }
}
