package de.hsfulda.campusdungeon.assessment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import de.hsfulda.campusdungeon.core.GameState;

class ExamFailedEventTest {

    @Test
    void trigger_increasesStressBy15() {
        GameState state = new GameState();

       

        ExamFailedEvent event = new ExamFailedEvent();

        event.trigger(state);

        assertEquals( 15, state.getStressLevel());
    }
}