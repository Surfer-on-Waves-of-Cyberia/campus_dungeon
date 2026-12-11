package de.hsfulda.campusdungeon.world;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import de.hsfulda.campusdungeon.npc.NpcEncounter;
import de.hsfulda.campusdungeon.npc.NpcFactory;
import org.junit.jupiter.api.Test;

class LocationNpcTest {

    @Test
    void locationStoresNpcEncounters() {
        Location location = new Location("Mensa", "Es riecht nach Gulasch.");
        NpcEncounter mensaErna = NpcFactory.createMensaErna();

        location.addNpc(mensaErna);

        assertThat(location.getNpcs()).containsExactly(mensaErna);
    }

    @Test
    void findsNpcIgnoringCase() {
        Location location = new Location("Mensa", "Es riecht nach Gulasch.");
        location.addNpc(NpcFactory.createMensaErna());

        assertThat(location.findNpc("mensa-erna")).isPresent();
    }

    @Test
    void findsNpcByShortName() {
        Location location = new Location("Bibliothek", "Es ist still.");
        location.addNpc(NpcFactory.createSarah());

        assertThat(location.findNpc("sarah")).isPresent();
    }

    @Test
    void returnsEmptyResultForUnknownNpc() {
        Location location = new Location("Mensa", "Es riecht nach Gulasch.");

        assertThat(location.findNpc("Sarah")).isEmpty();
    }

    @Test
    void rejectsMissingNpcEncounter() {
        Location location = new Location("Mensa", "Es riecht nach Gulasch.");

        assertThatThrownBy(() -> location.addNpc(null))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void exposedNpcListCannotBeModified() {
        Location location = new Location("Mensa", "Es riecht nach Gulasch.");

        assertThatThrownBy(() -> location.getNpcs().add(NpcFactory.createMensaErna()))
            .isInstanceOf(UnsupportedOperationException.class);
    }
}
