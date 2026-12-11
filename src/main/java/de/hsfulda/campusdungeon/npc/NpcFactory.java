package de.hsfulda.campusdungeon.npc;

import java.util.Arrays;
import java.util.List;

/**
 * Erzeugt die NPCs des Standard-Campus mit ihren Dialogen.
 */
public final class NpcFactory {

    private NpcFactory() {
    }

    /** Erzeugt Prof. Grimmig mit seinem Verspätungsdialog. */
    public static NpcEncounter createProfessorGrimmig() {
        Npc npc = new Npc("Prof. Grimmig", 30);
        DialogNode start = createChoiceNode(
            "Warum sind Sie schon wieder zu spät?",
            new Choice("Entschuldigung, das passiert nicht wieder.", 25,
                "Bereiten Sie sich nächstes Mal besser vor."),
            new Choice("Der Bus war schuld!", -15, "Ausreden verbessern Ihre Note auch nicht.")
        );
        NpcReaction reaction = new NpcReaction(
            "Prof. Grimmig nickt widerwillig.",
            "Prof. Grimmig wird noch wütender."
        );
        return createEncounter(npc, start, reaction);
    }

    /** Erzeugt Sarah mit ihrem Lerngruppen-Dialog. */
    public static NpcEncounter createSarah() {
        Npc npc = new Npc("Kommilitonin Sarah", 65);
        DialogNode start = createChoiceNode(
            "Lernen wir gemeinsam für die Prüfung?",
            new Choice("Klar, gemeinsam schaffen wir das.", 15,
                "Sarah zeigt dir ihre Zusammenfassung."),
            new Choice("Nein, ich lerne lieber allein.", -25,
                "Sarah klappt ihren Laptop enttäuscht zu.")
        );
        NpcReaction reaction = new NpcReaction(
            "Sarah lächelt und rückt einen Stuhl heran.",
            "Sarah ist von deiner Antwort enttäuscht."
        );
        return createEncounter(npc, start, reaction);
    }

    /** Erzeugt Mensa-Erna mit ihrem Mensa-Dialog. */
    public static NpcEncounter createMensaErna() {
        Npc npc = new Npc("Mensa-Erna", 50);
        DialogNode start = createChoiceNode(
            "Und, wie schmeckt das Montagsgulasch?",
            new Choice("Wie immer hervorragend!", 20, "Erna legt dir eine Extraportion auf."),
            new Choice("Ist das wirklich Gulasch?", -30,
                "Erna nimmt den Nachtisch wieder vom Tablett.")
        );
        NpcReaction reaction = new NpcReaction(
            "Mensa-Erna strahlt zufrieden.",
            "Mensa-Erna stemmt wütend die Hände in die Hüften."
        );
        return createEncounter(npc, start, reaction);
    }

    private static DialogNode createChoiceNode(String prompt, Choice... choices) {
        List<DialogOption> options = Arrays.stream(choices)
            .map(choice -> new DialogOption(
                choice.optionText(),
                choice.moodEffect(),
                new DialogNode(choice.resultText(), List.of())
            ))
            .toList();
        return new DialogNode(prompt, options);
    }

    private static NpcEncounter createEncounter(Npc npc, DialogNode start, NpcReaction reaction) {
        return new NpcEncounter(npc, new DialogTree(start), reaction);
    }

    private record Choice(String optionText, int moodEffect, String resultText) {
    }
}
