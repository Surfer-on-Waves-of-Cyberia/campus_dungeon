package de.hsfulda.campusdungeon.core;

/**
 * Ein Spielereignis, das von verschiedenen Modulen (Pruefungen, NPCs)
 * implementiert und vom EventManager im GameLoop verarbeitet wird.
 */
public interface GameEvent {
    void trigger(GameState state);
}






