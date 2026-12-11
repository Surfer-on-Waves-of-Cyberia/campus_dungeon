package de.hsfulda.campusdungeon.assessment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class QuestionTest {

    @Test
    void questionStoresTextAndAnswer() {
        Question question = new Question(
                "What does TDD mean?",
                "Test Driven Development",
                "TDD",
                "EASY"
        );

        assertEquals("What does TDD mean?", question.getQuestion());
        assertEquals("Test Driven Development", question.getCorrectAnswer());
    }
}