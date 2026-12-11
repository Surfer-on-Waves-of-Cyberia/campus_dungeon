package de.hsfulda.campusdungeon.core;

/**
 * Testimplementierung eines GameEvents, das 
 * beim Ausführen den Stresslevel des GameStates verändert.
*/
public class TestStressEvent implements GameEvent {

    private final int stressAmount;

    public TestStressEvent(int stressAmount) {
        this.stressAmount = stressAmount;
    }

    @Override
    public void trigger(GameState state) {
        state.increaseStress(stressAmount);
    }
}