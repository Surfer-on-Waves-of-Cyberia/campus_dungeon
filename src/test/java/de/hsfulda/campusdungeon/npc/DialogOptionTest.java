package de.hsfulda.campusdungeon.npc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class DialogOptionTest {

    @Test
    void optionStoresTextAndMoodEffect() {
        DialogOption option = new DialogOption("Ich entschuldige mich.", 15);

        assertThat(option.text()).isEqualTo("Ich entschuldige mich.");
        assertThat(option.moodEffect()).isEqualTo(15);
    }

    @Test
    void optionRejectsEmptyText() {
        assertThatThrownBy(() -> new DialogOption(" ", 10))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void applyingOptionChangesNpcMood() {
        Npc npc = new Npc("Prof. Grimmig", 40);
        DialogOption option = new DialogOption("Ich reiche die Abgabe nach.", 20);

        option.applyTo(npc);

        assertThat(npc.getMood()).isEqualTo(60);
        assertThat(npc.isCalmed()).isTrue();
    }

    @Test
    void optionRejectsMissingNpc() {
        DialogOption option = new DialogOption("Hallo", 5);

        assertThatThrownBy(() -> option.applyTo(null))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void optionCanLeadToNextDialogNode() {
        DialogNode nextNode = new DialogNode("Das klingt schon besser.", java.util.List.of());
        DialogOption option = new DialogOption("Ich entschuldige mich.", 15, nextNode);

        assertThat(option.nextNode()).isSameAs(nextNode);
        assertThat(option.endsDialog()).isFalse();
    }

    @Test
    void optionWithoutNextNodeEndsDialog() {
        DialogOption option = new DialogOption("Auf Wiedersehen.", 0);

        assertThat(option.nextNode()).isNull();
        assertThat(option.endsDialog()).isTrue();
    }
}
