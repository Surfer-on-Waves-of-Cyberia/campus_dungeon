package de.hsfulda.campusdungeon.npc;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class NpcFactoryTest {

    @Test
    void createsAngryProfessorGrimmigWithBranchingDialog() {
        NpcEncounter encounter = NpcFactory.createProfessorGrimmig();

        assertThat(encounter.npc().getName()).isEqualTo("Prof. Grimmig");
        assertThat(encounter.npc().getMood()).isEqualTo(30);
        assertThat(encounter.npc().isAngry()).isTrue();
        assertThat(encounter.dialog().getCurrentNode().getOptions()).hasSize(2);
    }

    @Test
    void apologyCalmsProfessorGrimmig() {
        NpcEncounter encounter = NpcFactory.createProfessorGrimmig();

        String reaction = encounter.chooseOption(0);

        assertThat(encounter.npc().getMood()).isEqualTo(55);
        assertThat(encounter.npc().isCalmed()).isTrue();
        assertThat(reaction).isEqualTo("Prof. Grimmig nickt widerwillig.");
    }

    @Test
    void createsSarahWithStudyDialog() {
        NpcEncounter encounter = NpcFactory.createSarah();

        assertThat(encounter.npc().getName()).isEqualTo("Kommilitonin Sarah");
        assertThat(encounter.npc().getMood()).isEqualTo(65);
        assertThat(encounter.dialog().getCurrentNode().getOptions()).hasSize(2);
    }

    @Test
    void refusingSarahMakesHerAngry() {
        NpcEncounter encounter = NpcFactory.createSarah();

        String reaction = encounter.chooseOption(1);

        assertThat(encounter.npc().getMood()).isEqualTo(40);
        assertThat(encounter.npc().isAngry()).isTrue();
        assertThat(reaction).isEqualTo("Sarah ist von deiner Antwort enttäuscht.");
    }

    @Test
    void createsMensaErnaWithCanteenDialog() {
        NpcEncounter encounter = NpcFactory.createMensaErna();

        assertThat(encounter.npc().getName()).isEqualTo("Mensa-Erna");
        assertThat(encounter.npc().getMood()).isEqualTo(50);
        assertThat(encounter.dialog().getCurrentNode().getOptions()).hasSize(2);
    }

    @Test
    void complaintMakesMensaErnaAngry() {
        NpcEncounter encounter = NpcFactory.createMensaErna();

        String reaction = encounter.chooseOption(1);

        assertThat(encounter.npc().getMood()).isEqualTo(20);
        assertThat(encounter.npc().isAngry()).isTrue();
        assertThat(reaction).isEqualTo("Mensa-Erna stemmt wütend die Hände in die Hüften.");
    }
}
