package quizmaker;
import java.util.Scanner;

public class quziapp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Array of questions, options, and correct answers
        String[] questions = {
            "What is the capital of France?",
            "Which planet is known as the Red Planet?",
            "What is 2 + 2?",
            "Who wrote 'Romeo and Juliet'?",
            "What is the largest ocean on Earth?"
        };
        
        String[][] options = {
            {"A) Paris", "B) London", "C) Berlin", "D) Madrid"},
            {"A) Venus", "B) Mars", "C) Jupiter", "D) Saturn"},
            {"A) 3", "B) 4", "C) 5", "D) 6"},
            {"A) Shakespeare", "B) Dickens", "C) Twain", "D) Austen"},
            {"A) Atlantic", "B) Indian", "C) Arctic", "D) Pacific"}
        };
        
        char[] correctAnswers = {'A', 'B', 'B', 'A', 'D'};
        
        int score = 0;
        int totalQuestions = questions.length;
        
        System.out.println("Welcome to the Quiz Maker!");
        System.out.println("Answer each question by typing A, B, C, or D.\n");
        
        for (int i = 0; i < totalQuestions; i++) {
            System.out.println("Question " + (i + 1) + ": " + questions[i]);
            for (String option : options[i]) {
                System.out.println(option);
            }
            
            char userAnswer;
            while (true) {
                System.out.print("Your answer: ");
                String input = scanner.nextLine().toUpperCase();
                if (input.length() == 1 && "ABCD".contains(input)) {
                    userAnswer = input.charAt(0);
                    break;
                } else {
                    System.out.println("Invalid input. Please enter A, B, C, or D.");
                }
            }
            
            if (userAnswer == correctAnswers[i]) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! The correct answer is " + correctAnswers[i] + ".\n");
            }
        }
        
        System.out.println("Quiz completed!");
        System.out.println("Your score: " + score + "/" + totalQuestions);
        double percentage = (double) score / totalQuestions * 100;
        System.out.printf("Percentage: %.2f%%\n", percentage);
        
        if (percentage >= 80) {
            System.out.println("Excellent! You did great.");
        } else if (percentage >= 50) {
            System.out.println("Good job! Keep practicing.");
        } else {
            System.out.println("Better luck next time!");
        }
        
        scanner.close();
    }
}
