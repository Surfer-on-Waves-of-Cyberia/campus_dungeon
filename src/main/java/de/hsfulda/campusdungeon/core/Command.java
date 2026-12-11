package de.hsfulda.campusdungeon.core;

import de.hsfulda.campusdungeon.world.Campus;
import de.hsfulda.campusdungeon.npc.DialogController;

/**
 * Ein vom CommandParser erzeugtes Kommando, z. B. "geh bibliothek",
 * wird zu Command("geh", "bibliothek") oder ("invertar", "")
 */
public record Command(String verb, String target) {

    public Command {
        // Validierung auf null-Wert
        if (verb == null || verb.isBlank()) {
            throw new IllegalArgumentException("Verb must not be empty.");
        }
    }

    public boolean execute(Campus campus, GameState state, OutputRenderer renderer) {
        return execute(campus, state, renderer, null);
    }

    public boolean execute(Campus campus, GameState state, OutputRenderer renderer,
            DialogController dialogController) {
        DialogCommandHandler dialogCommands = new DialogCommandHandler(campus, renderer, dialogController);
        switch (verb) {
            case "geh":
                // Implementiert von Paul (Campus-Integration)
                if (campus.canMoveTo(target)) {
                    campus.setCurrentLocation(target);
                    renderer.showMessage("Du gehst zu " + target + ".");
                } else {
                    renderer.showMessage("Dort kannst du nicht hingehen.");
                }
                return true;
            case "inventar":
                // Integration mit Karina
                renderer.showInventory(state.getInventory());
                // TODO: um weitere Aktionen erweitern
                return true;
            case "personen":
                dialogCommands.showPeople();
                return true;
            case "rede":
                dialogCommands.startDialog(target);
                return true;
            case "antwort":
                dialogCommands.chooseOption(target);
                return true;
            case "quit":
                renderer.showMessage("Wieder nach Hause!");
                // TODO: auf ja/nein warten und das Spiel beenden
                return false;
            default:
                renderer.showMessage("Ich habe das nicht verstanden!");
                return true;
        }
    }
}
