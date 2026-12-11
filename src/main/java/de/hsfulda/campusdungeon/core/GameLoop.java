package de.hsfulda.campusdungeon.core;

import java.util.Scanner;
import de.hsfulda.campusdungeon.npc.DialogController;
import de.hsfulda.campusdungeon.world.Campus;

public class GameLoop {
    private final CommandParser parser;
    private final GameState state;
    private final OutputRenderer renderer;
    private final EventManager manager;
    private final Campus campus;
    private final DialogController dialogController;
    private boolean running = true;

    public GameLoop(CommandParser parser, GameState state, OutputRenderer renderer, EventManager manager, Campus campus) {
        this(parser, state, renderer, manager, campus, new DialogController(renderer));
    }

    public GameLoop(CommandParser parser, GameState state, OutputRenderer renderer, EventManager manager, Campus campus,
            DialogController dialogController) {
        this.parser = parser;
        this.state = state;
        this.renderer = renderer;
        this.manager = manager;
        this.campus = campus;
        this.dialogController = dialogController;
    }

    // Default-Methode für normalen Spielstart
    public void run() {
        run(new Scanner(System.in));
    }

    // Testbare Methode
    public void run(Scanner scanner) {
        renderer.showMessage("Campus Dungeon");

        while (running) {
            renderer.showMessage("> ");

            String input = scanner.nextLine();

            Command cmd = parser.parse(input);

            if (!executeCommand(cmd)) {
                running = false; 
            }
        }
        
        renderer.showMessage("Spiel beendet.");
    }

    public void terminate() {
        this.running = false;
    }

    private boolean executeCommand(Command command) {
        boolean continues = command.execute(campus, state, renderer, dialogController);
        if (continues) {
            manager.executeEvents(state);
        }
        return continues;
    }
}
