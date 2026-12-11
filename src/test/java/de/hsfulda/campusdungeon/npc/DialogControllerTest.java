package de.hsfulda.campusdungeon.npc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import java.util.List;

import de.hsfulda.campusdungeon.core.OutputRenderer;
import org.junit.jupiter.api.Test;

class DialogControllerTest {

    @Test
    void startShowsFirstDialogNode() {
        OutputRenderer renderer = mock(OutputRenderer.class);
        DialogController controller = new DialogController(renderer);
        NpcEncounter encounter = NpcFactory.createSarah();

        controller.start(encounter);

        verify(renderer).showDialog(
            "Kommilitonin Sarah",
            "Lernen wir gemeinsam für die Prüfung?",
            List.of("Klar, gemeinsam schaffen wir das.", "Nein, ich lerne lieber allein.")
        );
        assertThat(controller.isDialogActive()).isTrue();
    }

    @Test
    void choiceShowsReactionAndNextNode() {
        OutputRenderer renderer = mock(OutputRenderer.class);
        DialogController controller = new DialogController(renderer);
        controller.start(NpcFactory.createProfessorGrimmig());

        controller.chooseOption(0);

        verify(renderer).showMessage("Prof. Grimmig nickt widerwillig.");
        verify(renderer).showDialog(
            "Prof. Grimmig",
            "Bereiten Sie sich nächstes Mal besser vor.",
            List.of()
        );
        assertThat(controller.isDialogActive()).isFalse();
    }

    @Test
    void terminalChoiceEndsActiveDialog() {
        OutputRenderer renderer = mock(OutputRenderer.class);
        DialogOption goodbye = new DialogOption("Tschüss", 0);
        DialogNode start = new DialogNode("Bis bald", List.of(goodbye));
        NpcEncounter encounter = new NpcEncounter(
            new Npc("Sarah", 50),
            new DialogTree(start),
            new NpcReaction("Tschüss", "Tschüss")
        );
        DialogController controller = new DialogController(renderer);
        controller.start(encounter);

        controller.chooseOption(0);

        assertThat(controller.isDialogActive()).isFalse();
    }

    @Test
    void choiceWithoutActiveDialogIsRejected() {
        DialogController controller = new DialogController(mock(OutputRenderer.class));

        assertThatThrownBy(() -> controller.chooseOption(0))
            .isInstanceOf(IllegalStateException.class);
    }
}
