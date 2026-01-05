package quizapp;
import java.util.*;

public class Quiz implements Gradable {
    private List<Question> list = new ArrayList<>();
    private int correctCount = 0;

    public void add(Question q) {
        list.add(q);
    }

    public void checkAll() {
        Scanner sc = new Scanner(System.in);
        for (Question q : list) {
            System.out.println(q.getText());
            if (q instanceof MultipleChoiceQuestion m) {
                m.showOptions();
                System.out.print("Cevap (A/B/C/D): ");
            } else {
                System.out.print("Cevap (True/False): ");
            }
            String a = sc.nextLine();
            if (q.checkAnswer(a)) {
                correctCount++;
                System.out.println("Doğru!\n");
            } else {
                System.out.println("Yanlış!\n");
            }
        }
        sc.close();
    }

    @Override
    public double calculateScore() {
        return (correctCount * 100.0) / list.size();
    }

    public int size() {
        return list.size();
    }
}
