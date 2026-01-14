import java.util.*;

class ATM {
    private double balance = 10000;
    private ArrayList<String> history = new ArrayList<>();

    void deposit(double amount) {
        balance += amount;
        history.add("Deposited: " + amount);
        System.out.println("Amount Deposited Successfully!");
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            history.add("Withdrawn: " + amount);
            System.out.println("Please collect your cash.");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    void transfer(double amount, String toUser) {
        if (amount <= balance) {
            balance -= amount;
            history.add("Transferred " + amount + " to " + toUser);
            System.out.println("Transfer Successful!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    void showHistory() {
        System.out.println("---- Transaction History ----");
        for (String h : history) {
            System.out.println(h);
        }
    }

    double getBalance() {
        return balance;
    }
}

public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();

        String userId = "user123";
        String pin = "1234";

        System.out.print("Enter User ID: ");
        String uid = sc.next();
        System.out.print("Enter PIN: ");
        String upin = sc.next();

        if (uid.equals(userId) && upin.equals(pin)) {
            int choice;
            do {
                System.out.println("\n----- ATM MENU -----");
                System.out.println("1. Transaction History");
                System.out.println("2. Withdraw");
                System.out.println("3. Deposit");
                System.out.println("4. Transfer");
                System.out.println("5. Quit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        atm.showHistory();
                        break;
                    case 2:
                        System.out.print("Enter amount: ");
                        atm.withdraw(sc.nextDouble());
                        break;
                    case 3:
                        System.out.print("Enter amount: ");
                        atm.deposit(sc.nextDouble());
                        break;
                    case 4:
                        System.out.print("Enter amount: ");
                        double amt = sc.nextDouble();
                        System.out.print("Enter receiver ID: ");
                        String toUser = sc.next();
                        atm.transfer(amt, toUser);
                        break;
                    case 5:
                        System.out.println("Thank you for using ATM.");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
                System.out.println("Current Balance: " + atm.getBalance());
            } while (choice != 5);
        } else {
            System.out.println("Invalid Credentials!");
        }
    }
}
