package de.hsfulda.campusdungeon.core;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Scanner;

import de.hsfulda.campusdungeon.npc.DialogController;
import de.hsfulda.campusdungeon.npc.NpcEncounter;
import de.hsfulda.campusdungeon.world.Campus;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class GameLoopDialogTest {

    @Test
    void gameLoopUsesSameDialogControllerForTalkAndAnswerCommands() {
        OutputRenderer renderer = mock(OutputRenderer.class);
        EventManager eventManager = mock(EventManager.class);
        DialogController dialogController = mock(DialogController.class);
        when(dialogController.isDialogActive()).thenReturn(true);
        Campus campus = Campus.createDefaultCampus();
        GameLoop gameLoop = new GameLoop(
            new CommandParser(),
            new GameState(),
            renderer,
            eventManager,
            campus,
            dialogController
        );

        gameLoop.run(new Scanner("rede mensa-erna\nantwort 0\nquit\n"));

        ArgumentCaptor<NpcEncounter> encounter = ArgumentCaptor.forClass(NpcEncounter.class);
        verify(dialogController).start(encounter.capture());
        verify(dialogController).chooseOption(0);
        assertThat(encounter.getValue().npc().getName()).isEqualTo("Mensa-Erna");
    }
}
