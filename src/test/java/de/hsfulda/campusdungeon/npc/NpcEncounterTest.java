package de.hsfulda.campusdungeon.npc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class NpcEncounterTest {

    @Test
    void choiceUpdatesMoodAdvancesDialogAndReturnsReaction() {
        Npc npc = new Npc("Sarah", 45);
        DialogNode next = new DialogNode("Danke!", List.of());
        DialogOption option = new DialogOption("Ich helfe dir.", 10, next);
        DialogTree dialog = new DialogTree(new DialogNode("Hast du kurz Zeit?", List.of(option)));
        NpcReaction reaction = new NpcReaction("Super, danke!", "Dann eben nicht.");
        NpcEncounter encounter = new NpcEncounter(npc, dialog, reaction);

        String reactionText = encounter.chooseOption(0);

        assertThat(npc.getMood()).isEqualTo(55);
        assertThat(dialog.getCurrentNode()).isSameAs(next);
        assertThat(reactionText).isEqualTo("Super, danke!");
    }

    @Test
    void encounterRejectsMissingParts() {
        Npc npc = new Npc("Sarah", 50);
        DialogTree dialog = new DialogTree(new DialogNode("Hallo", List.of()));
        NpcReaction reaction = new NpcReaction("Hallo", "Verschwinde");

        assertThatThrownBy(() -> new NpcEncounter(null, dialog, reaction))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new NpcEncounter(npc, null, reaction))
            .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new NpcEncounter(npc, dialog, null))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
