package de.hsfulda.campusdungeon.world;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import de.hsfulda.campusdungeon.npc.NpcEncounter;

/**
 * Ein Ort auf dem Campus, z. B. die Mensa oder die Bibliothek.
 */
public class Location {

    private static final String EXITS_LABEL = " (Ausgaenge: ";

    private final String name;
    private String description;
    private final List<String> exits;
    private final List<NpcEncounter> npcEncounters;
    private boolean locked;
    private boolean visited;

    public Location(String name, String description) {
        this.name = name;
        this.description = description;
        this.exits = new ArrayList<>();
        this.npcEncounters = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    /**
     * Prueft, ob diese Location den angegebenen Namen traegt,
     * unabhaengig von Gross- und Kleinschreibung.
     */
    public boolean isNamed(String candidateName) {
        return name.equalsIgnoreCase(candidateName);
    }

    public String getDescription() {
        return description;
    }

    /**
     * Aktualisiert die Beschreibung dieses Ortes, z. B. wenn sich der
     * Zustand im Spielverlauf aendert.
     */
    public void updateDescription(String newDescription) {
        this.description = newDescription;
    }

    public List<String> getExits() {
        return Collections.unmodifiableList(exits);
    }

    public void addExit(String exitName) {
        exits.add(exitName);
    }

    /**
     * Entfernt einen Ausgang, falls er existiert. Hat keine Wirkung,
     * wenn der angegebene Ausgang nicht vorhanden ist.
     */
    public void removeExit(String exitName) {
        exits.remove(exitName);
    }

    /**
     * Prueft, ob diese Location einen Ausgang mit dem angegebenen
     * Namen besitzt.
     */
    public boolean hasExit(String exitName) {
        return exits.stream().anyMatch(exit -> exit.equalsIgnoreCase(exitName));
    }

    /**
     * Fasst alle Ausgaenge dieses Ortes als lesbaren, kommagetrennten
     * Text zusammen, z. B. fuer die Anzeige an den Spieler.
     */
    public String getExitsDescription() {
        return String.join(", ", exits);
    }

    /**
     * Kombiniert Name, Beschreibung und Ausgaenge zu einem
     * vollstaendigen, anzeigefertigen Text fuer den Spieler.
     */
    public String getFullDescription() {
        String base = name + ": " + description;
        if (exits.isEmpty()) {
            return base;
        }
        return base + EXITS_LABEL + getExitsDescription() + ")";
    }

    public boolean isLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    public boolean isVisited() {
        return visited;
    }

    public void markVisited() {
        this.visited = true;
    }

    public void addNpc(NpcEncounter encounter) {
        if (encounter == null) {
            throw new IllegalArgumentException("NPC encounter must not be null.");
        }
        npcEncounters.add(encounter);
    }

    public List<NpcEncounter> getNpcs() {
        return Collections.unmodifiableList(npcEncounters);
    }

    public Optional<NpcEncounter> findNpc(String name) {
        return npcEncounters.stream()
            .filter(encounter -> encounter.npc().isNamed(name))
            .findFirst();
    }
}
