package de.hsfulda.campusdungeon.core;

import java.util.ArrayList;
import java.util.List;

/**
 * Verwaltet Spielereignisse und führt diese in der Reihenfolge ihrer
 * Registrierung aus.
 */
public class EventManager {
    private final List<GameEvent> events = new ArrayList<>();

    public void addEvent(GameEvent event) {
        if (event == null) {
            throw new IllegalArgumentException("Event must not be null.");
        }

        events.add(event);
    }

    public void executeEvents(GameState state) {
        if (state == null) {
            throw new IllegalArgumentException("Game state must not be null.");
        }

        for (GameEvent event : events) {
            executeEvent(event, state);
        }
        
        events.clear();
    }

    private void executeEvent(GameEvent event, GameState state) {
        event.trigger(state);
    }
    
    // TODO: now for testing, remove later
    public int getEventsCount() {
        return events.size();
    }
}
