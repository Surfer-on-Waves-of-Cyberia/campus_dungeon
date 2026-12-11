package de.hsfulda.campusdungeon.npc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class DialogNodeTest {

    @Test
    void nodeStoresTextAndOptionsInOrder() {
        DialogOption polite = new DialogOption("Guten Morgen.", 10);
        DialogOption rude = new DialogOption("Was gibt's?", -10);

        DialogNode node = new DialogNode("Sie wollten mich sprechen?", List.of(polite, rude));

        assertThat(node.getText()).isEqualTo("Sie wollten mich sprechen?");
        assertThat(node.getOptions()).containsExactly(polite, rude);
        assertThat(node.isEnd()).isFalse();
    }

    @Test
    void nodeWithNoOptionsIsDialogEnd() {
        DialogNode node = new DialogNode("Dann sehen wir uns in der Vorlesung.", List.of());

        assertThat(node.isEnd()).isTrue();
    }

    @Test
    void nodeRejectsEmptyText() {
        assertThatThrownBy(() -> new DialogNode(" ", List.of()))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void nodeRejectsMissingOptions() {
        assertThatThrownBy(() -> new DialogNode("Hallo", null))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void nodeKeepsAnIndependentOptionList() {
        List<DialogOption> options = new ArrayList<>();
        options.add(new DialogOption("Hallo", 5));
        DialogNode node = new DialogNode("Sarah winkt dir zu.", options);

        options.clear();

        assertThat(node.getOptions()).hasSize(1);
        assertThatThrownBy(() -> node.getOptions().clear())
            .isInstanceOf(UnsupportedOperationException.class);
    }
}
