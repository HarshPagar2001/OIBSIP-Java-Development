import java.util.*;

class OnlineExamination {
    static Scanner sc = new Scanner(System.in);
    static String username = "student";
    static String password = "1234";
    static String name = "Harsh";

    public static void main(String[] args) {

        System.out.println("===== ONLINE EXAMINATION SYSTEM =====");

        System.out.print("Enter Username: ");
        String u = sc.next();
        System.out.print("Enter Password: ");
        String p = sc.next();

        if (u.equals(username) && p.equals(password)) {
            int choice;
            do {
                System.out.println("\n1. Update Profile");
                System.out.println("2. Start Exam");
                System.out.println("3. Logout");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        updateProfile();
                        break;
                    case 2:
                        startExam();
                        break;
                    case 3:
                        System.out.println("Logged out successfully.");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } while (choice != 3);
        } else {
            System.out.println("Invalid Login Credentials!");
        }
    }

    static void updateProfile() {
        System.out.print("Enter new name: ");
        name = sc.next();
        System.out.print("Enter new password: ");
        password = sc.next();
        System.out.println("Profile updated successfully!");
    }

    static void startExam() {
        int score = 0;
        int timer = 30; // seconds (simulated)

        String[] questions = {
                "1. Java is a ___ language?\nA) Low-level\nB) High-level\nC) Machine-level\nD) Assembly",
                "2. Which keyword is used to inherit a class?\nA) this\nB) super\nC) extends\nD) implements",
                "3. JVM stands for?\nA) Java Virtual Machine\nB) Java Variable Method\nC) Joint Virtual Model\nD) None"
        };

        char[] answers = {'B', 'C', 'A'};

        System.out.println("\nExam started! Time: " + timer + " seconds");

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            System.out.print("Enter answer (A/B/C/D): ");
            char ans = sc.next().toUpperCase().charAt(0);

            if (ans == answers[i]) {
                score++;
            }
        }

        System.out.println("\nExam Submitted Automatically!");
        System.out.println("Candidate: " + name);
        System.out.println("Your Score: " + score + "/" + questions.length);
    }
}
