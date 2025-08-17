import java.io.*;
import java.util.*;

class Question {
    String question;
    String[] options;
    int correctAnswer;

    public Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class QuizApplication {

    // Method to load questions from file
    public static List<Question> loadQuestions(String fileName) {
        List<Question> questions = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 6) {
                    String question = parts[0];
                    String[] options = {parts[1], parts[2], parts[3], parts[4]};
                    int correct = Integer.parseInt(parts[5].trim());
                    questions.add(new Question(question, options, correct));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading questions: " + e.getMessage());
        }
        return questions;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Question> questions = loadQuestions("C:/Users/Sunil/Desktop/questions.txt");

        if (questions.isEmpty()) {
            System.out.println("No questions found!");
            return;
        }

        // Shuffle questions randomly
        Collections.shuffle(questions);

        int score = 0;
        int qNo = 1;

        for (Question q : questions) {
            System.out.println("\nQ" + qNo + ". " + q.question);
            for (int i = 0; i < 4; i++) {
                System.out.println((i + 1) + ". " + q.options[i]);
            }

            System.out.print("Your Answer (1-4): ");
            int ans;
            try {
                ans = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                ans = -1; // invalid input
            }

            if (ans == q.correctAnswer) {
                System.out.println("Correct ✅");
                score++;
            } else {
                System.out.println("Wrong ❌" + "\nCorrect answer is: " + q.correctAnswer + "->" + q.options[q.correctAnswer - 1]);
            }

            // Ask user whether to continue or exit
            System.out.print("\nPress 1 to continue or 0 to exit: ");
            String choice = sc.nextLine().trim();
            if (choice.equals("0")) {
                System.out.println("\n Exiting quiz...");
                break;
            }

            qNo++;
        }

        System.out.println("\n Quiz Completed!");
        System.out.println("Your Score: " + score + " / " + (qNo));
    }
}

