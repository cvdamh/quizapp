package quizapp;

public class TrueFalseQuestion extends Question {

    public TrueFalseQuestion(String text, String correct) {
        super(text, correct);
    }

    @Override
    public boolean checkAnswer(String answer) {
        return answer.equalsIgnoreCase(correct);
    }
}
