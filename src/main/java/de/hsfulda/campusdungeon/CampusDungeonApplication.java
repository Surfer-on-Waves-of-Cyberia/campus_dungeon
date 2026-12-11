package de.hsfulda.campusdungeon;

import de.hsfulda.campusdungeon.core.CommandParser;
import de.hsfulda.campusdungeon.core.ConsoleOutputRenderer;
import de.hsfulda.campusdungeon.core.EventManager;
import de.hsfulda.campusdungeon.core.GameLoop;
import de.hsfulda.campusdungeon.core.GameState;
import de.hsfulda.campusdungeon.core.OutputRenderer;
import de.hsfulda.campusdungeon.world.Campus;

/**
 * Startpunkt für das textbasierte Campus-Dungeon-Spiel.
 */
public final class CampusDungeonApplication {

    private CampusDungeonApplication() {
    }

    public static void main(String[] args) {
        OutputRenderer renderer = new ConsoleOutputRenderer();
        GameLoop gameLoop = new GameLoop(
            new CommandParser(),
            new GameState(),
            renderer,
            new EventManager(),
            Campus.createDefaultCampus()
        );
        gameLoop.run();
    }
}
