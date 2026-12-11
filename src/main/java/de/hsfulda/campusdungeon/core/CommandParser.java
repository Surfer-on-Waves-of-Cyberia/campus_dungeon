package de.hsfulda.campusdungeon.core;

/**
 * Wandelt eine rohe Benutzereingabe in ein Command um.
 */
public class CommandParser {

    public Command parse(String input) {
        
        validateInput(input);

        String normalizedInput = normalizeInput(input);
        String[] parts = splitInput(normalizedInput);

        String verb = parts[0];
        String target = parts.length > 1 ? parts[1] : "";

        return new Command(verb, target);

    }

    private void validateInput(String input) { 
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("Input must not be empty or null.");
        }
    }

    private String normalizeInput(String input) {
        return input.trim().toLowerCase();
    }

    private String[] splitInput(String input) {
        return input.split("\\s+", 2);
    }

}