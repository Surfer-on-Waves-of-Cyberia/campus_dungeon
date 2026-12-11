package de.hsfulda.campusdungeon.core;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import de.hsfulda.campusdungeon.npc.DialogController;
import de.hsfulda.campusdungeon.npc.NpcEncounter;
import de.hsfulda.campusdungeon.world.Campus;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class CommandDialogTest {

    private final Campus campus = Campus.createDefaultCampus();
    private final GameState state = new GameState();
    private final OutputRenderer renderer = mock(OutputRenderer.class);
    private final DialogController dialogController = mock(DialogController.class);

    @Test
    void talkCommandStartsDialogWithNpcAtCurrentLocation() {
        Command command = new Command("rede", "mensa-erna");

        boolean continues = command.execute(campus, state, renderer, dialogController);

        ArgumentCaptor<NpcEncounter> encounter = ArgumentCaptor.forClass(NpcEncounter.class);
        verify(dialogController).start(encounter.capture());
        assertThat(encounter.getValue().npc().getName()).isEqualTo("Mensa-Erna");
        assertThat(continues).isTrue();
    }

    @Test
    void talkCommandReportsNpcMissingFromCurrentLocation() {
        new Command("rede", "Sarah").execute(campus, state, renderer, dialogController);

        verify(renderer).showMessage("Diese Person ist hier nicht.");
    }

    @Test
    void answerCommandForwardsSelectedIndex() {
        when(dialogController.isDialogActive()).thenReturn(true);

        new Command("antwort", "1").execute(campus, state, renderer, dialogController);

        verify(dialogController).chooseOption(1);
    }

    @Test
    void answerCommandRejectsMissingActiveDialog() {
        when(dialogController.isDialogActive()).thenReturn(false);

        new Command("antwort", "0").execute(campus, state, renderer, dialogController);

        verify(renderer).showMessage("Du führst gerade keinen Dialog.");
    }

    @Test
    void peopleCommandListsNpcsAtCurrentLocation() {
        new Command("personen", "").execute(campus, state, renderer, dialogController);

        verify(renderer).showMessage("Anwesend: Mensa-Erna");
    }
}
