package de.hsfulda.campusdungeon.npc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class NpcTest {

    @Test
    void npcStoresNameAndMood() {
        Npc npc = new Npc("Prof. Grimmig", 60);

        assertThat(npc.getName()).isEqualTo("Prof. Grimmig");
        assertThat(npc.getMood()).isEqualTo(60);
    }

    @Test
    void npcRejectsEmptyName() {
        assertThatThrownBy(() -> new Npc(" ", 50))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void moodStaysWithinAllowedRange() {
        Npc npc = new Npc("Mensa-Erna", 50);

        npc.changeMood(80);
        assertThat(npc.getMood()).isEqualTo(Npc.MAX_MOOD);

        npc.changeMood(-150);
        assertThat(npc.getMood()).isEqualTo(Npc.MIN_MOOD);
    }

    @Test
    void moodDeterminesNpcReactionState() {
        Npc npc = new Npc("Sarah", 49);

        assertThat(npc.isAngry()).isTrue();
        assertThat(npc.isCalmed()).isFalse();

        npc.changeMood(1);

        assertThat(npc.isCalmed()).isTrue();
        assertThat(npc.isAngry()).isFalse();
    }
}
