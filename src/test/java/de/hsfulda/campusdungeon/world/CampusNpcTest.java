package de.hsfulda.campusdungeon.world;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CampusNpcTest {

    private final Campus campus = Campus.createDefaultCampus();

    @Test
    void cafeteriaContainsMensaErna() {
        assertThat(campus.getLocation("Mensa").orElseThrow().findNpc("Mensa-Erna")).isPresent();
    }

    @Test
    void libraryContainsSarah() {
        assertThat(campus.getLocation("Bibliothek").orElseThrow().findNpc("Kommilitonin Sarah")).isPresent();
    }

    @Test
    void lectureHallContainsProfessorGrimmig() {
        assertThat(campus.getLocation("Hoersaal").orElseThrow().findNpc("Prof. Grimmig")).isPresent();
    }

    @Test
    void otherLocationsHaveNoNpcByDefault() {
        assertThat(campus.getLocation("PC-Pools").orElseThrow().getNpcs()).isEmpty();
    }
}
