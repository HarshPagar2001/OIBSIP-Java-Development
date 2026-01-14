import java.util.*;

class OnlineReservationSystem {
    static Scanner sc = new Scanner(System.in);
    static String username = "admin";
    static String password = "1234";

    static int pnr = 1001;
    static Map<Integer, String> reservations = new HashMap<>();

    public static void main(String[] args) {

        System.out.println("===== ONLINE RESERVATION SYSTEM =====");

        // Login
        System.out.print("Enter Username: ");
        String u = sc.next();
        System.out.print("Enter Password: ");
        String p = sc.next();

        if (u.equals(username) && p.equals(password)) {
            int choice;
            do {
                System.out.println("\n1. Reservation");
                System.out.println("2. Cancellation");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        reserve();
                        break;
                    case 2:
                        cancel();
                        break;
                    case 3:
                        System.out.println("Thank you for using the system.");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } while (choice != 3);
        } else {
            System.out.println("Invalid Login Credentials!");
        }
    }

    static void reserve() {
        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Train Number: ");
        int trainNo = sc.nextInt();

        String trainName = (trainNo == 101) ? "Rajdhani Express" : "Generic Express";

        System.out.print("Enter Class Type: ");
        String classType = sc.next();

        System.out.print("Enter Date of Journey: ");
        String date = sc.next();

        System.out.print("From: ");
        String from = sc.next();

        System.out.print("To: ");
        String to = sc.next();

        String details = "Name: " + name +
                ", Train: " + trainName +
                ", Class: " + classType +
                ", Date: " + date +
                ", From: " + from +
                ", To: " + to;

        reservations.put(pnr, details);
        System.out.println("Reservation Successful!");
        System.out.println("Your PNR Number: " + pnr);
        pnr++;
    }

    static void cancel() {
        System.out.print("Enter PNR Number: ");
        int p = sc.nextInt();

        if (reservations.containsKey(p)) {
            System.out.println("Reservation Details: ");
            System.out.println(reservations.get(p));
            System.out.print("Confirm Cancellation (yes/no): ");
            String confirm = sc.next();

            if (confirm.equalsIgnoreCase("yes")) {
                reservations.remove(p);
                System.out.println("Ticket Cancelled Successfully!");
            }
        } else {
            System.out.println("PNR not found!");
        }
    }
}
