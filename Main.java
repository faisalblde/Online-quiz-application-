
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();

        while (true) {

            System.out.println("\n================================");
            System.out.println("   ONLINE QUIZ APPLICATION");
            System.out.println("================================");

            System.out.println("1. Student Registration");
            System.out.println("2. Student Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {

                case "1":

                    System.out.print("Enter username: ");
                    String newUser = sc.nextLine();

                    System.out.print("Enter password: ");
                    String newPass = sc.nextLine();

                    if (newUser.isBlank() ||
                        newPass.isBlank() ||
                        newUser.contains("|") ||
                        newPass.contains("|")) {

                        System.out.println("Enter valid details!");

                    } else if (auth.register(newUser, newPass)) {

                        System.out.println("Registration Successful!");

                    } else {

                        System.out.println("Username already exists!");
                    }

                    break;

                case "2":

                    System.out.print("Enter username: ");
                    String username = sc.nextLine();

                    System.out.print("Enter password: ");
                    String password = sc.nextLine();

                    if (auth.login(username, password)) {

                        System.out.println("Login Successful!");
                        System.out.println("Welcome " + username);

                        // Open Student Dashboard
                        studentDashboard(sc, username);

                    } else {

                        System.out.println("Invalid username or password!");
                    }

                    break;

                case "3":

                    System.out.print("Enter admin username: ");
                    String adminUser = sc.nextLine();

                    System.out.print("Enter admin password: ");
                    String adminPass = sc.nextLine();

                    if (adminUser.equals("admin") &&
                        adminPass.equals("admin123")) {

                        System.out.println("Admin Login Successful!");
                        System.out.println("Welcome Admin!");

                    } else {

                        System.out.println("Invalid Admin Credentials!");
                    }

                    break;

                case "4":

                    System.out.println("Thank you for using our application!");

                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }

    // STUDENT DASHBOARD METHOD

    public static void studentDashboard(
            Scanner sc, String username) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("       STUDENT DASHBOARD");
            System.out.println("================================");

            System.out.println("1. Start Core Java Quiz");
            System.out.println("2. Logout");

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {

                case "1":

                    Quiz.startQuiz(sc, username);
                    break;

                case "2":

                    System.out.println("Student Logged Out!");
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}
