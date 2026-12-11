package de.hsfulda.campusdungeon.assessment;

public class Exam {

    private static final int PASSING_SCORE = 50;

    private int points = 0;

    public void addPoints(int points) {
        this.points += points;
    }

    public int getPoints() {
        return points;
    }

    public boolean hasPassed() {
        return points >= PASSING_SCORE;
    }

    public void resetPoints() {
        points = 0;
    }
}