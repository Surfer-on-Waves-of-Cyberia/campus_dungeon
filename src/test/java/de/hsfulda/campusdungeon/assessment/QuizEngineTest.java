package de.hsfulda.campusdungeon.assessment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class QuizEngineTest {

    @Test
    void addQuestion_storesQuestion() {
        QuizEngine quiz = new QuizEngine();

        Question question = new Question(
                "What is CI?",
                "Continuous Integration",
                "CI",
                "EASY"
        );

        quiz.addQuestion(question);

        assertEquals(question, quiz.getQuestion(0));
    }

    @Test
void checkAnswer_returnsTrueForCorrectAnswer() {
    QuizEngine quiz = new QuizEngine();

    Question question = new Question(
            "What does TDD stand for?",
            "Test Driven Development",
            "TDD",
            "EASY"
    );

    boolean result = quiz.checkAnswer(
            question,
            "Test Driven Development"
    );

    assertTrue(result);
}
@Test
void checkAnswer_returnsFalseForWrongAnswer() {
    QuizEngine quiz = new QuizEngine();

    Question question = new Question(
            "What does CI stand for?",
            "Continuous Integration",
            "CI",
            "EASY"
    );

    boolean result = quiz.checkAnswer(
            question,
            "Continuous Deployment"
    );

    assertFalse(result);
}
@Test
void increaseScore_incrementsScore() {
    QuizEngine quiz = new QuizEngine();

    quiz.increaseScore();

    assertEquals(1, quiz.getScore());
}

@Test
void getScore_returnsZeroInitially() {
    QuizEngine quiz = new QuizEngine();

    assertEquals(0, quiz.getScore());
}

@Test
void getQuestionCount_returnsZeroInitially() {
    QuizEngine quiz = new QuizEngine();

    assertEquals(0, quiz.getQuestionCount());
}
@Test
void getQuestionCount_returnsNumberOfAddedQuestions() {
    QuizEngine quizEngine = new QuizEngine();

    Question question1 = new Question(
            "What is Java?",
            "Programming Language",
            "Programming",
            "Easy"
    );

    Question question2 = new Question(
            "What is Git?",
            "Version Control",
            "Tools",
            "Easy"
    );

    quizEngine.addQuestion(question1);
    quizEngine.addQuestion(question2);

    assertEquals(2, quizEngine.getQuestionCount());
}
}