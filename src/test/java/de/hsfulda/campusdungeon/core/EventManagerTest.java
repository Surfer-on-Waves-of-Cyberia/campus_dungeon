package de.hsfulda.campusdungeon.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class EventManagerTest {
    @Test
    void EventManagerRejectsNullEvents() {
        // arrange
        EventManager manager = new EventManager();

        // act + assert 
        assertThrows(
            IllegalArgumentException.class,
            () -> manager.addEvent(null)
        );
    }

    @Test
    void EventManagerRejectsNullGameState() {
        // arrange
        EventManager manager = new EventManager();
        GameEvent event = new TestStressEvent(0);

        // act
        manager.addEvent(event);

        // assert 
        assertThrows(
            IllegalArgumentException.class,
            () -> manager.executeEvents(null)
        );
    }

    @Test
    void EventManagerStoresEventsAndExecutesThem() {
        // arrange
        GameState state = new GameState();
        EventManager manager = new EventManager();

        GameEvent firstEvent = new TestStressEvent(20);
        GameEvent secondEvent = new TestStressEvent(30);

        // act I
        manager.addEvent(firstEvent);
        manager.addEvent(secondEvent);

        // assert I
        assertEquals(2, manager.getEventsCount());

        // act II
        manager.executeEvents(state);

        // assert II
        assertEquals(0, manager.getEventsCount());
        assertEquals(50, state.getStressLevel());
    }
}
