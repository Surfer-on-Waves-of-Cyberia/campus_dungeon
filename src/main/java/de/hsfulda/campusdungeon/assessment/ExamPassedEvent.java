package de.hsfulda.campusdungeon.assessment;


import de.hsfulda.campusdungeon.core.GameEvent;
import de.hsfulda.campusdungeon.core.GameState;
public class ExamPassedEvent implements GameEvent {

    private static final int EXAM_PASSED_STRESS_REDUCTION = 10;

    @Override
    public void trigger(GameState state) {
        state.decreaseStress(EXAM_PASSED_STRESS_REDUCTION);
        state.advanceWeek();
    }
}