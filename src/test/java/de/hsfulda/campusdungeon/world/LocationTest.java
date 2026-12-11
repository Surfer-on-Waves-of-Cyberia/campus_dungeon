package de.hsfulda.campusdungeon.world;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LocationTest {

    @Test
    void neueLocationIstNichtBesuchtUndNichtGesperrt() {
        // arrange
        Location location = createTestLocation("Mensa");

        // act
        boolean visited = location.isVisited();
        boolean locked = location.isLocked();

        // assert
        assertFalse(visited);
        assertFalse(locked);
    }

    @Test
    void markVisitedSetztVisitedAufTrue() {
        // arrange
        Location location = createTestLocation("Bibliothek");

        // act
        location.markVisited();

        // assert
        assertTrue(location.isVisited());
    }

    @Test
    void addExitFuegtAusgangHinzu() {
        // arrange
        Location location = createTestLocation("Hoersaal");

        // act
        location.addExit("Mensa");

        // assert
        assertTrue(location.hasExit("Mensa"));
    }

    @Test
    void removeExitEntferntAusgang() {
        // arrange
        Location location = createTestLocation("Mensa");
        location.addExit("Bibliothek");

        // act
        location.removeExit("Bibliothek");

        // assert
        assertFalse(location.hasExit("Bibliothek"));
    }

    @Test
    void hasExitErkenntVorhandenenAusgang() {
        // arrange
        Location location = createTestLocation("Mensa");
        location.addExit("Bibliothek");

        // act
        boolean hasExit = location.hasExit("Bibliothek");

        // assert
        assertTrue(hasExit);
    }

    @Test
    void hasExitErkenntFehlendenAusgang() {
        // arrange
        Location location = createTestLocation("Mensa");

        // act
        boolean hasExit = location.hasExit("Bibliothek");

        // assert
        assertFalse(hasExit);
    }

    @Test
    void getExitsDescriptionFasstAusgaengeZusammen() {
        // arrange
        Location location = createTestLocation("Mensa");
        location.addExit("Bibliothek");
        location.addExit("Hoersaal");

        // act
        String description = location.getExitsDescription();

        // assert
        assertTrue(description.contains("Bibliothek"));
        assertTrue(description.contains("Hoersaal"));
    }

    @Test
    void getFullDescriptionEnthaeltNameUndBeschreibung() {
        // arrange
        Location location = createTestLocation("Mensa");

        // act
        String fullDescription = location.getFullDescription();

        // assert
        assertTrue(fullDescription.contains("Mensa"));
        assertTrue(fullDescription.contains("Beschreibung"));
    }

    @Test
    void isNamedErkenntExaktenNamen() {
        // arrange
        Location location = createTestLocation("Mensa");

        // act
        boolean isNamed = location.isNamed("Mensa");

        // assert
        assertTrue(isNamed);
    }

    @Test
    void isNamedIgnoriertGrossKleinschreibung() {
        // arrange
        Location location = createTestLocation("Mensa");

        // act
        boolean isNamed = location.isNamed("mensa");

        // assert
        assertTrue(isNamed);
    }

    /**
     * Erzeugt eine Test-Location mit gegebenem Namen und einer
     * neutralen Platzhalter-Beschreibung, da der Beschreibungstext
     * fuer die meisten Tests hier keine Rolle spielt.
     */
    private static Location createTestLocation(String name) {
        return new Location(name, "Beschreibung");
    }
}