package de.hsfulda.campusdungeon.npc;

import java.util.List;

/**
 * Ein Abschnitt eines Dialogs mit NPC-Text und auswählbaren Antworten.
 */
public class DialogNode {

    private final String text;
    private final List<DialogOption> options;

    public DialogNode(String text, List<DialogOption> options) {
        this.text = NpcValidation.requireText(text, "Dialog text must not be empty.");
        NpcValidation.requireNonNull(options, "Dialog options must not be null.");
        if (options.stream().anyMatch(option -> option == null)) {
            throw new IllegalArgumentException("Dialog options must not be null.");
        }

        this.options = List.copyOf(options);
    }

    public String getText() {
        return text;
    }

    public List<DialogOption> getOptions() {
        return options;
    }

    public List<String> getOptionTexts() {
        return options.stream()
            .map(DialogOption::text)
            .toList();
    }

    public boolean isEnd() {
        return options.isEmpty();
    }
}
