package quizapp;

public class MultipleChoiceQuestion extends Question {
    private String[] options;

    public MultipleChoiceQuestion(String text, String correct, String[] options) {
        super(text, correct);
        this.options = options;
    }

    @Override
    public boolean checkAnswer(String answer) {
        return answer.equalsIgnoreCase(correct);
    }

    public void showOptions() {
        for (String o : options) {
            System.out.println(o);
        }
    }
}
