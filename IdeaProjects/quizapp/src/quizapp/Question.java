package quizapp;

public abstract class Question {
    protected String text;
    protected String correct;

    public Question(String text, String correct) {
        this.text = text;
        this.correct = correct;
    }

    public String getText() {
        return text;
    }

    public abstract boolean checkAnswer(String answer);
}
