package de.hsfulda.campusdungeon.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class CommandParserTest {

    @Test
    void parseNullOderLeerzeichenWirftException() {
       CommandParser parser = new CommandParser();

       assertThrows(IllegalArgumentException.class,
            () -> parser.parse(null));

        assertThrows(IllegalArgumentException.class,
            () -> parser.parse("   "));
    }

    @Test
    void parseSimpleOneWordCommand() {
        CommandParser parser = new CommandParser();

        Command command = parser.parse("hilfe");

        assertEquals("hilfe", command.verb());
        assertEquals("", command.target());
    }

    @Test
    void parseSimpleTwoWordsCommand() {
        CommandParser parser = new CommandParser();

        Command command = parser.parse("geh bibliothek");

        assertEquals("geh", command.verb());
        assertEquals("bibliothek", command.target());
    }

    @Test
    void parseTwoWordsCommandWithWhitespacesAndUppercase() {
        CommandParser parser = new CommandParser();

        Command command = parser.parse("  GeH   BiBLIOtHEK  ");

        assertEquals("geh", command.verb());
        assertEquals("bibliothek", command.target());
    }
}