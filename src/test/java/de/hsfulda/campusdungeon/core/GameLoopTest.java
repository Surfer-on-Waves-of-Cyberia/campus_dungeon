package de.hsfulda.campusdungeon.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import de.hsfulda.campusdungeon.world.Campus;

import static org.junit.jupiter.api.Assertions.*;

class GameLoopTest {

    private GameLoop gameLoop;
    private CommandParser parser;
    private GameState state;
    private OutputRenderer renderer;
    private EventManager manager;
    private Campus campus;

    @BeforeEach
    void setUp() {

        parser = new CommandParser();
        state = new GameState();
        renderer = new ConsoleOutputRenderer();
        manager = new EventManager();
        campus = Campus.createDefaultCampus();

        gameLoop = new GameLoop(parser, state, renderer, manager, campus);
    }

    @Test
    void testGameLoopStopsOnQuitCommand() {
        String simulatedInput = "quit\n";
        Scanner scanner = new Scanner(simulatedInput);

        assertDoesNotThrow(() -> {
            gameLoop.run(scanner);
        }, "Das Spiel sollte sich nach 'quit' beenden.");
    }

    @Test
    void testInitialState() {
        assertNotNull(gameLoop, "GameLoop sollte initialisiert sein");
    }

    @Test
    void testInventoryCommandDisplaysContent() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        
        Command cmd = parser.parse("inventar");
        cmd.execute(campus, state, renderer);

        String output = outputStream.toString();
        assertTrue(output.contains("Inventory is empty"));

        System.setOut(System.out); // Standard wiederherstellen
    }
}