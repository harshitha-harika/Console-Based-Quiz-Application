import java.util.Scanner;

public class Quiz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[][] questions = {
            {"What is the capital of India?", "1. Mumbai", "2. New Delhi", "3. Kolkata", "4. Chennai", "2"},
            {"2 + 2 equals?", "1. 3", "2. 4", "3. 5", "4. 6", "2"},
            {"Which language runs on JVM?", "1. Python", "2. C++", "3. Java", "4. Ruby", "3"}
        };

        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\nQ" + (i+1) + ": " + questions[i][0]);
            for (int j = 1; j <= 4; j++) {
                System.out.println(questions[i][j]);
            }

            System.out.print("Enter your answer (1-4): ");
            String answer = scanner.nextLine();

            if (answer.equals(questions[i][5])) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer is option " + questions[i][5]);
            }
        }

        System.out.println("\nQuiz Completed! Your score: " + score + "/" + questions.length);
        scanner.close();
    }
}
