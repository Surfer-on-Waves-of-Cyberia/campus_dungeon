package de.hsfulda.campusdungeon.core;

public class ExamPassedEvent implements GameEvent {

    
    @Override
public void trigger(GameState state) {
    state.setStressLevel(state.getStressLevel() - 10);
    state.setWeek(state.getWeek() + 1);
}
}