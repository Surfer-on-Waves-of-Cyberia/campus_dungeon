package de.hsfulda.campusdungeon.assessment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import de.hsfulda.campusdungeon.core.GameState;

class ExamPassedEventTest {

    @Test
    void trigger_decreasesStressAndAdvancesWeek() {
        GameState state = new GameState();

        state.setStressLevel(20);

        ExamPassedEvent event = new ExamPassedEvent();

        event.trigger(state);

        assertEquals(10, state.getStressLevel());
        assertEquals(2, state.getWeek());
    }
}