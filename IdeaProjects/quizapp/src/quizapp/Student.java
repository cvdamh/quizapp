package quizapp;

public class Student {
    private String name;
    private double score;

    public Student(String name) {
        this.name = name;
    }

    public void setScore(double s) {
        score = s;
    }

    public void show() {
        System.out.println("Öğrenci: " + name);
        System.out.println("Skor: " + score + "%");
    }
}
