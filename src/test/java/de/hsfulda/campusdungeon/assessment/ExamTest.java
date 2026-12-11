package de.hsfulda.campusdungeon.assessment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExamTest {

    @Test
    void addPoints_increasesExamPoints() {
        Exam exam = new Exam();

        exam.addPoints(30);

        assertEquals(30, exam.getPoints());
    }

    @Test
    void hasPassed_returnsTrueWhenPointsReachPassingScore() {
        Exam exam = new Exam();

        exam.addPoints(50);

        assertTrue(exam.hasPassed());
    }

    @Test
    void hasPassed_returnsFalseWhenPointsAreBelowPassingScore() {
        Exam exam = new Exam();

        exam.addPoints(40);

        assertFalse(exam.hasPassed());
    }

    @Test
    void resetPoints_setsPointsBackToZero() {
        Exam exam = new Exam();

        exam.addPoints(70);
        exam.resetPoints();

        assertEquals(0, exam.getPoints());
    }
}