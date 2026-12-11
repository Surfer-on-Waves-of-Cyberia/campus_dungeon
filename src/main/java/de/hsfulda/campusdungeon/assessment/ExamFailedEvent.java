package de.hsfulda.campusdungeon.assessment;


import de.hsfulda.campusdungeon.core.GameEvent;
import de.hsfulda.campusdungeon.core.GameState;

public class ExamFailedEvent implements GameEvent {
 private static final int EXAM_FAILURE_STRESS_PENALTY = 15;

    @Override
    public void trigger(GameState state) {
        
            state.increaseStress(EXAM_FAILURE_STRESS_PENALTY);
           
        }
    }

