package de.hsfulda.campusdungeon.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class GameEventTest {

    @Test
    void stressEventChangesStressLevelOfGameState() {
        // arrange
        GameState state = new GameState();
        GameEvent event = new TestStressEvent(50);

        // act
        event.trigger(state);

        // assert
        assertEquals(50, state.getStressLevel());
    }
}