package quizapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuestionTests {

    @Test
    void testMCQ() {
        MultipleChoiceQuestion q = new MultipleChoiceQuestion(
                "3+5 kaç eder?", "B",
                new String[]{"A) 6", "B) 8", "C) 7", "D) 9"}
        );

        assertTrue(q.checkAnswer("B"));
        assertFalse(q.checkAnswer("A"));
    }

    @Test
    void testTF() {
        TrueFalseQuestion q = new TrueFalseQuestion("Java OOP mi?", "True");

        assertTrue(q.checkAnswer("true"));
        assertFalse(q.checkAnswer("false"));
    }
}
