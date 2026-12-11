package de.hsfulda.campusdungeon.npc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class DialogTreeTest {

    @Test
    void dialogStartsAtGivenNode() {
        DialogNode start = new DialogNode("Guten Morgen.", List.of());

        DialogTree dialog = new DialogTree(start);

        assertThat(dialog.getCurrentNode()).isSameAs(start);
        assertThat(dialog.isFinished()).isFalse();
    }

    @Test
    void choosingOptionChangesMoodAndAdvancesDialog() {
        Npc npc = new Npc("Prof. Grimmig", 35);
        DialogNode next = new DialogNode("Entschuldigung angenommen.", List.of());
        DialogOption answer = new DialogOption("Es tut mir leid.", 20, next);
        DialogTree dialog = new DialogTree(new DialogNode("Schon wieder zu spät?", List.of(answer)));

        dialog.chooseOption(0, npc);

        assertThat(npc.getMood()).isEqualTo(55);
        assertThat(dialog.getCurrentNode()).isSameAs(next);
    }

    @Test
    void optionWithoutNextNodeFinishesDialog() {
        DialogOption goodbye = new DialogOption("Bis später.", 0);
        DialogTree dialog = new DialogTree(new DialogNode("Tschüss.", List.of(goodbye)));

        dialog.chooseOption(0, new Npc("Sarah", 70));

        assertThat(dialog.isFinished()).isTrue();
        assertThat(dialog.getCurrentNode()).isNull();
    }

    @Test
    void dialogRejectsUnknownOption() {
        DialogTree dialog = new DialogTree(new DialogNode("Hallo.", List.of()));

        assertThatThrownBy(() -> dialog.chooseOption(0, new Npc("Sarah", 70)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void restartReturnsToStartNode() {
        DialogOption goodbye = new DialogOption("Tschüss.", 0);
        DialogNode start = new DialogNode("Hallo.", List.of(goodbye));
        DialogTree dialog = new DialogTree(start);
        dialog.chooseOption(0, new Npc("Mensa-Erna", 50));

        dialog.restart();

        assertThat(dialog.getCurrentNode()).isSameAs(start);
        assertThat(dialog.isFinished()).isFalse();
    }
}
