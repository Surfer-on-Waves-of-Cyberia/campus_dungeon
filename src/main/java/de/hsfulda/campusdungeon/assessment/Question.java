package de.hsfulda.campusdungeon.assessment;

public class Question {

    private final String question;
    private final String correctAnswer;
    private final String category;
    private final String difficulty;

    public Question(String question, String correctAnswer, String category, String difficulty) {
        this.question = question;
        this.correctAnswer = correctAnswer;
        this.category = category;
        this.difficulty = difficulty;
    }

    public String getQuestion() {
        return question;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getCategory() {
        return category;
    }

    public String getDifficulty() {
        return difficulty;
    }
}