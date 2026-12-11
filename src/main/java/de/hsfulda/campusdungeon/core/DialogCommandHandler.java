package de.hsfulda.campusdungeon.core;

import java.util.stream.Collectors;

import de.hsfulda.campusdungeon.npc.DialogController;
import de.hsfulda.campusdungeon.npc.NpcEncounter;
import de.hsfulda.campusdungeon.world.Campus;

final class DialogCommandHandler {

    private final Campus campus;
    private final OutputRenderer renderer;
    private final DialogController dialogController;

    DialogCommandHandler(Campus campus, OutputRenderer renderer, DialogController dialogController) {
        this.campus = campus;
        this.renderer = renderer;
        this.dialogController = dialogController;
    }

    void showPeople() {
        String names = campus.getCurrentLocation().getNpcs().stream()
            .map(encounter -> encounter.npc().getName())
            .collect(Collectors.joining(", "));

        if (names.isEmpty()) {
            renderer.showMessage("Hier ist gerade niemand.");
            return;
        }
        renderer.showMessage("Anwesend: " + names);
    }

    void startDialog(String npcName) {
        if (dialogController == null) {
            renderer.showMessage("Dialoge sind nicht verfügbar.");
            return;
        }

        NpcEncounter encounter = campus.getCurrentLocation().findNpc(npcName).orElse(null);
        if (encounter == null) {
            renderer.showMessage("Diese Person ist hier nicht.");
            return;
        }
        dialogController.start(encounter);
    }

    void chooseOption(String option) {
        if (dialogController == null || !dialogController.isDialogActive()) {
            renderer.showMessage("Du führst gerade keinen Dialog.");
            return;
        }

        try {
            dialogController.chooseOption(parseOptionIndex(option));
        } catch (IllegalArgumentException exception) {
            renderer.showMessage("Diese Antwort gibt es nicht.");
        }
    }

    private int parseOptionIndex(String option) {
        return Integer.parseInt(option);
    }
}
