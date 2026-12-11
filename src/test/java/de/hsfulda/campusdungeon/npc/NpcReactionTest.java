package de.hsfulda.campusdungeon.npc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class NpcReactionTest {

    private final NpcReaction reaction = new NpcReaction(
        "Na gut, wir versuchen es noch einmal.",
        "So kommen wir nicht weiter!"
    );

    @Test
    void returnsCalmedTextForCalmedNpc() {
        Npc npc = new Npc("Prof. Grimmig", 50);

        assertThat(reaction.getTextFor(npc)).isEqualTo("Na gut, wir versuchen es noch einmal.");
    }

    @Test
    void returnsAngryTextForAngryNpc() {
        Npc npc = new Npc("Prof. Grimmig", 49);

        assertThat(reaction.getTextFor(npc)).isEqualTo("So kommen wir nicht weiter!");
    }

    @Test
    void rejectsEmptyReactionText() {
        assertThatThrownBy(() -> new NpcReaction(" ", "Wütend"))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsMissingNpc() {
        assertThatThrownBy(() -> reaction.getTextFor(null))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
