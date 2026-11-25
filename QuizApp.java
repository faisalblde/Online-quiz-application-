
import java.util.Scanner;

public class QuizApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "Which language is used for Android development?",
            "Which keyword is used to create an object in Java?",
            "Which method is the starting point of Java?",
            "Which data type stores whole numbers?",
            "Which symbol is used to end a Java statement?"
        };

        String[][] options = {
            {"1. Java", "2. HTML", "3. CSS", "4. SQL"},
            {"1. class", "2. new", "3. static", "4. void"},
            {"1. start()", "2. run()", "3. main()", "4. print()"},
            {"1. String", "2. float", "3. int", "4. char"},
            {"1. :", "2. ;", "3. ,", "4. ."}
        };

        int[] answers = {1, 2, 3, 3, 2};

        int score = 0;

        System.out.println("================================");
        System.out.println("     ONLINE QUIZ APPLICATION");
        System.out.println("================================");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("\nWelcome " + name + "!");
        System.out.println("Quiz is starting...");
        System.out.println("Total Questions: " + questions.length);

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\nQuestion " + (i + 1));
            System.out.println(questions[i]);

            for (int j = 0; j < options[i].length; j++) {
                System.out.println(options[i][j]);
            }

            System.out.print("Enter your answer (1-4): ");
            int choice = sc.nextInt();

            if (choice == answers[i]) {
                System.out.println("Correct Answer!");
                score++;
            } else if (choice >= 1 && choice <= 4) {
                System.out.println("Wrong Answer!");
                System.out.println(
                    "Correct option: " + options[i][answers[i] - 1]
                );
            } else {
                System.out.println("Invalid option!");
            }
        }

        System.out.println("\n================================");
        System.out.println("          QUIZ RESULT");
        System.out.println("================================");

        System.out.println("Student Name: " + name);
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " +
                           (questions.length - score));

        double percentage =
            (score * 100.0) / questions.length;

        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 80) {
            System.out.println("Result: Excellent!");
        } else if (percentage >= 50) {
            System.out.println("Result: Passed!");
        } else {
            System.out.println("Result: Failed!");
        }

        System.out.println("Thank you for attending the quiz!");

        sc.close();
    }
}
