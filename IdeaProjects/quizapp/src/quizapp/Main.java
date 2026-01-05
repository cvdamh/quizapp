package quizapp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Student name: ");
        String name = sc.nextLine();

        Student s = new Student(name);
        Quiz q = new Quiz();

        // 5 soruyu dosyadan yükle
        QuestionLoader.load("questions.txt", q);

        // sınavı başlat
        q.checkAll();

        // sonucu göster
        s.setScore(q.calculateScore());
        s.show();
    }
}
