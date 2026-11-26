
import java.util.Scanner;

public class Quiz {

    public static int startQuiz(Scanner sc, String name) {

        String[] questions = {
            "1. Who developed Java?",
            "2. Which keyword is used to create an object?",
            "3. Which method is the entry point of Java?",
            "4. Which data type stores whole numbers?",
            "5. Which keyword is used for inheritance?",
            "6. Which concept supports multiple forms?",
            "7. Which collection does not allow duplicates?",
            "8. Which keyword is used to inherit a class?",
            "9. Which block is used to handle exceptions?",
            "10. Which keyword is used to create a constant?"
        };

        String[][] options = {
            {"1. James Gosling", "2. Dennis Ritchie",
             "3. Bjarne Stroustrup", "4. Guido van Rossum"},

            {"1. class", "2. new", "3. static", "4. void"},

            {"1. start()", "2. run()", "3. main()", "4. print()"},

            {"1. float", "2. char", "3. int", "4. String"},

            {"1. final", "2. extends", "3. static", "4. import"},

            {"1. Encapsulation", "2. Inheritance",
             "3. Polymorphism", "4. Compilation"},

            {"1. ArrayList", "2. LinkedList",
             "3. HashSet", "4. Vector"},

            {"1. implements", "2. extends",
             "3. package", "4. super"},

            {"1. try-catch", "2. if-else",
             "3. for loop", "4. switch"},

            {"1. static", "2. final",
             "3. public", "4. private"}
        };

        int[] answers = {1, 2, 3, 3, 2, 3, 3, 2, 1, 2};

        int score = 0;

        System.out.println("\n================================");
        System.out.println("        CORE JAVA QUIZ");
        System.out.println("================================");
        System.out.println("Student Name: " + name);
        System.out.println("Total Questions: " + questions.length);

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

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
                System.out.println("Correct Answer: "
                        + options[i][answers[i] - 1]);
            } else {
                System.out.println("Invalid option!");
            }
        }

        double percentage =
                (score * 100.0) / questions.length;

        System.out.println("\n================================");
        System.out.println("          QUIZ RESULT");
        System.out.println("================================");

        System.out.println("Student Name: " + name);
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " +
                (questions.length - score));
        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 80) {
            System.out.println("Grade: Excellent!");
        } else if (percentage >= 50) {
            System.out.println("Grade: Passed!");
        } else {
            System.out.println("Grade: Failed!");
        }

        System.out.println("================================");

        return score;
    }
}



