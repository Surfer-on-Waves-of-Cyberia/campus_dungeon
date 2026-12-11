package de.hsfulda.campusdungeon.assessment;

import java.util.ArrayList;
import java.util.List;

public class QuizEngine {

    private int score = 0;
    private final List<Question> questions = new ArrayList<>();

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public Question getQuestion(int index) {
        return questions.get(index);
    }
    public int getQuestionCount() {
    return questions.size();
    }
    public boolean checkAnswer(Question question, String answer) {
        return question.getCorrectAnswer().equalsIgnoreCase(answer);
    }

    public void increaseScore() {
        score++;
    }

    public int getScore() {
        return score;
    }
}