package de.hsfulda.campusdungeon.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class CommandTest {

    @Test
    void commandSpeichertVerbUndTarget() {
        // arrange

        // act
        Command command = new Command("geh", "bibliothek");

        // assert
        assertEquals("geh", command.verb());
        assertEquals("bibliothek", command.target());
    }

    @Test
    void verbDarfNichtNullSein() {
        // arrange

        // act + assert
        assertThrows(IllegalArgumentException.class,
                () -> new Command(null, "bibliothek"));
    }

    @Test
    void verbDarfNichtLeerSein() {
        // arrange

        // act + assert
        assertThrows(IllegalArgumentException.class,
                () -> new Command(" ", "bibliothek"));
    }

}
