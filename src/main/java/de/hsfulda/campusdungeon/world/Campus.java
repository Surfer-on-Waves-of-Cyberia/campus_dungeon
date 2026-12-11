package de.hsfulda.campusdungeon.world;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import de.hsfulda.campusdungeon.npc.NpcFactory;

/**
 * Verwaltet alle Orte des Campus und den aktuellen Standort des Spielers.
 */
public class Campus {

    private final Map<String, Location> locations = new HashMap<>();
    private Location currentLocation;

    public void addLocation(Location location) {
        locations.put(location.getName(), location);
    }

    public Optional<Location> getLocation(String name) {
        return locations.values().stream()
            .filter(location -> location.isNamed(name))
            .findFirst();
    }

    public void setCurrentLocation(String name) {
        Location target = getLocation(name)
            .orElseThrow(() -> new IllegalArgumentException("Unbekannter Ort: " + name));
        this.currentLocation = target;
        target.markVisited();
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public boolean canMoveTo(String targetName) {
        if (currentLocation == null) {
            return false;
        }
        return getLocation(targetName)
            .map(target -> currentLocation.hasExit(target.getName()))
            .orElse(false);
    }

    public boolean isLocationLocked(String name) {
        return getLocation(name)
            .map(Location::isLocked)
            .orElse(false);
    }

    /**
     * Liefert die Namen aller Orte, die vom aktuellen Standort aus
     * direkt erreichbar sind. Liefert eine leere Liste, wenn noch
     * kein aktueller Standort gesetzt wurde.
     */
    public List<String> getAvailableExits() {
        if (currentLocation == null) {
            return Collections.emptyList();
        }
        return currentLocation.getExits();
    }

    /**
     * Liefert die Namen aller Orte, die der Spieler bereits besucht
     * hat, z. B. fuer Statistiken oder den Speicherstand.
     */
    public List<String> getVisitedLocationNames() {
        List<String> visitedNames = new ArrayList<>();
        for (Location location : locations.values()) {
            if (location.isVisited()) {
                visitedNames.add(location.getName());
            }
        }
        return visitedNames;
    }

    /**
     * Prueft, ob der Spieler bereits alle Orte des Campus besucht
     * hat, z. B. als Fortschritts- oder Sieg-Bedingung.
     */
    public boolean allLocationsVisited() {
        for (Location location : locations.values()) {
            if (!location.isVisited()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Liefert die Namen aller Orte des Campus, unabhaengig davon,
     * ob sie bereits besucht wurden, z. B. fuer Debugging oder eine
     * Uebersichtskarte.
     */
    public List<String> getAllLocationNames() {
        return new ArrayList<>(locations.keySet());
    }

    public static Campus createDefaultCampus() {
        Campus campus = new Campus();

        Location mensa = new Location("Mensa",
            "Der Geruch von Montagsgulasch haengt schwer in der Luft. "
            + "Ein Schild verkuendet: 'Heute leider kein Pudding.'");

        Location bibliothek = new Location("Bibliothek",
            "Stille herrscht, bis auf das verzweifelte Tippen eines Studenten kurz vor der Deadline.");

        Location hoersaal = new Location("Hoersaal",
            "Ein Beamer flackert. Irgendwo in der letzten Reihe schnarcht jemand leise.");

        Location studienbuero = new Location("Studienbuero",
            "Ein Aushang verkuendet Oeffnungszeiten, die sich seit dem letzten Semester nicht geaendert haben: nie.");

        Location foodtrailer = new Location("Foodtrailer",
            "Fuenf Tage die Woche Campus-Streetfood. Die Schlange ist laenger als die Warteliste fuers Seminar.");

        Location pcPools = new Location("PC-Pools",
            "Zeilen Code auf 30 Bildschirmen gleichzeitig. Mindestens 5 davon zeigen einen roten Compiler-Fehler.");

        Location cafeChaos = new Location("Cafe Chaos",
            "Der Name ist Programm: Bestellungen dauern laenger als eine Kompilierung mit fehlenden Abhaengigkeiten.");

        Location pruefungsamt = createLockedPruefungsamt();

        placeDefaultNpcs(mensa, bibliothek, hoersaal);

        connectBidirectional(mensa, bibliothek);
        connectBidirectional(mensa, hoersaal);
        connectBidirectional(mensa, studienbuero);
        connectBidirectional(bibliothek, pruefungsamt);
        connectBidirectional(bibliothek, studienbuero);
        connectBidirectional(hoersaal, foodtrailer);
        connectBidirectional(hoersaal, pcPools);
        connectBidirectional(hoersaal, cafeChaos);
        connectBidirectional(foodtrailer, pcPools);
        connectBidirectional(pcPools, cafeChaos);

        registerLocations(campus, mensa, bibliothek, hoersaal, studienbuero,
            pruefungsamt, foodtrailer, pcPools, cafeChaos);

        campus.setCurrentLocation("Mensa");

        return campus;
    }

    private static Location createLockedPruefungsamt() {
        Location pruefungsamt = new Location("Pruefungsamt",
            "Die Oeffnungszeiten sind so kryptisch wie eine Java-StackOverflowError-Meldung.");
        pruefungsamt.setLocked(true);
        return pruefungsamt;
    }

    private static void placeDefaultNpcs(Location mensa, Location bibliothek, Location hoersaal) {
        mensa.addNpc(NpcFactory.createMensaErna());
        bibliothek.addNpc(NpcFactory.createSarah());
        hoersaal.addNpc(NpcFactory.createProfessorGrimmig());
    }

    /**
     * Verbindet zwei Locations in beide Richtungen, damit man von
     * jeder aus zur anderen navigieren kann. Vermeidet, dass man beim
     * manuellen Verknuepfen versehentlich die Rueckrichtung vergisst.
     */
    private static void connectBidirectional(Location a, Location b) {
        a.addExit(b.getName());
        b.addExit(a.getName());
    }

    /**
     * Registriert mehrere Locations auf einmal beim Campus, um die
     * wiederholten einzelnen addLocation-Aufrufe zu vermeiden.
     */
    private static void registerLocations(Campus campus, Location... locationsToAdd) {
        for (Location location : locationsToAdd) {
            campus.addLocation(location);
        }
    }
}
