package de.hsfulda.campusdungeon.world;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class CampusTest {

    @Test
    void setCurrentLocationSetztAktuellenOrt() {
        // arrange
        Campus campus = new Campus();
        Location mensa = new Location("Mensa", "Beschreibung");
        campus.addLocation(mensa);

        // act
        campus.setCurrentLocation("Mensa");

        // assert
        assertEquals(mensa, campus.getCurrentLocation());
    }

    @Test
    void setCurrentLocationMitUnbekanntemOrtWirftException() {
        // arrange
        Campus campus = new Campus();

        // act + assert
        assertThrows(IllegalArgumentException.class, () -> campus.setCurrentLocation("Unbekannt"));
    }

    @Test
    void pruefeGueltigenAusgangVomStandardCampus() {
        // arrange
        Campus campus = createCampusAt("Mensa");

        // act
        boolean canMove = campus.canMoveTo("Bibliothek");

        // assert
        assertTrue(canMove);
    }

    @Test
    void navigationIsCaseInsensitive() {
        Campus campus = createCampusAt("mensa");

        assertTrue(campus.canMoveTo("bibliothek"));
        campus.setCurrentLocation("bibliothek");
        assertEquals("Bibliothek", campus.getCurrentLocation().getName());
    }

    @Test
    void isLocationLockedErkenntGesperrtenOrt() {
        // arrange
        Campus campus = createCampusAt("Mensa");

        // act
        boolean locked = campus.isLocationLocked("Pruefungsamt");

        // assert
        assertTrue(locked);
    }

    @Test
    void cafeChaosIstVonPcPoolsAusErreichbar() {
        // arrange
        Campus campus = createCampusAt("PC-Pools");

        // act
        boolean canMove = campus.canMoveTo("Cafe Chaos");

        // assert
        assertTrue(canMove);
    }

    @Test
    void foodtrailerIstVonHoersaalAusErreichbar() {
        // arrange
        Campus campus = createCampusAt("Hoersaal");

        // act
        boolean canMove = campus.canMoveTo("Foodtrailer");

        // assert
        assertTrue(canMove);
    }

    @Test
    void pcPoolsIstVonHoersaalAusErreichbar() {
        // arrange
        Campus campus = createCampusAt("Hoersaal");

        // act
        boolean canMove = campus.canMoveTo("PC-Pools");

        // assert
        assertTrue(canMove);
    }

    @Test
    void studienbueroIstVonMensaAusErreichbar() {
        // arrange
        Campus campus = createCampusAt("Mensa");

        // act
        boolean canMove = campus.canMoveTo("Studienbuero");

        // assert
        assertTrue(canMove);
    }

    @Test
    void getAvailableExitsListetAusgaengeDesAktuellenOrts() {
        // arrange
        Campus campus = createCampusAt("Mensa");

        // act
        List<String> exits = campus.getAvailableExits();

        // assert
        assertTrue(exits.contains("Bibliothek"));
    }

    @Test
    void getVisitedLocationNamesEnthaeltStartort() {
        // arrange
        Campus campus = Campus.createDefaultCampus();

        // act
        List<String> visited = campus.getVisitedLocationNames();

        // assert
        assertTrue(visited.contains("Mensa"));
    }

    @Test
    void allLocationsVisitedIstFalseAmAnfang() {
        // arrange
        Campus campus = Campus.createDefaultCampus();

        // act
        boolean allVisited = campus.allLocationsVisited();

        // assert
        assertFalse(allVisited);
    }

    @Test
    void getAllLocationNamesEnthaeltAlleOrte() {
        // arrange
        Campus campus = Campus.createDefaultCampus();

        // act
        List<String> names = campus.getAllLocationNames();

        // assert
        assertTrue(names.contains("Mensa"));
        assertTrue(names.contains("Pruefungsamt"));
    }

    /**
     * Erzeugt den Standard-Campus und setzt den Spieler direkt an den
     * angegebenen Ort, um Wiederholung in den Erreichbarkeits-Tests
     * zu vermeiden.
     */
    private static Campus createCampusAt(String locationName) {
        Campus campus = Campus.createDefaultCampus();
        campus.setCurrentLocation(locationName);
        return campus;
    }
}
