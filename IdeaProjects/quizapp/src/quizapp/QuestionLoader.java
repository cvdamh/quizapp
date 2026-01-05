package quizapp;

import java.io.BufferedReader;
import java.io.FileReader;

public class QuestionLoader {
    public static void load(String fileName, Quiz q) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        String line;

        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] p = line.split("\\|");

            if (p[0].equalsIgnoreCase("MCQ")) {
                q.add(new MultipleChoiceQuestion(p[1], p[2], p[3].split(";")));
            } else if (p[0].equalsIgnoreCase("TF")) {
                q.add(new TrueFalseQuestion(p[1], p[2]));
            }
        }

        br.close();
    }
}
