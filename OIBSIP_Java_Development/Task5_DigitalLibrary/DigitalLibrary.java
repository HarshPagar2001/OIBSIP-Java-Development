import java.util.*;

class Book {
    int id;
    String name;
    boolean issued;

    Book(int id, String name) {
        this.id = id;
        this.name = name;
        this.issued = false;
    }
}

public class DigitalLibrary {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Book> books = new ArrayList<>();

    public static void main(String[] args) {

        books.add(new Book(1, "Java Programming"));
        books.add(new Book(2, "Data Structures"));
        books.add(new Book(3, "Operating Systems"));

        System.out.println("===== DIGITAL LIBRARY MANAGEMENT SYSTEM =====");
        System.out.println("1. Admin");
        System.out.println("2. User");
        System.out.print("Select Role: ");
        int role = sc.nextInt();

        if (role == 1) {
            adminMenu();
        } else if (role == 2) {
            userMenu();
        } else {
            System.out.println("Invalid role!");
        }
    }

    static void adminMenu() {
        int choice;
        do {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. View Books");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Book Name: ");
                    String name = sc.next();
                    books.add(new Book(id, name));
                    System.out.println("Book Added Successfully!");
                    break;

                case 2:
                    System.out.print("Enter Book ID to remove: ");
                    int removeId = sc.nextInt();
                    books.removeIf(b -> b.id == removeId);
                    System.out.println("Book Removed!");
                    break;

                case 3:
                    viewBooks();
                    break;

                case 4:
                    System.out.println("Admin logged out.");
                    break;
            }
        } while (choice != 4);
    }

    static void userMenu() {
        int choice;
        do {
            System.out.println("\n--- User Menu ---");
            System.out.println("1. View Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewBooks();
                    break;

                case 2:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();
                    for (Book b : books) {
                        if (b.id == issueId && !b.issued) {
                            b.issued = true;
                            System.out.println("Book Issued Successfully!");
                            break;
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    for (Book b : books) {
                        if (b.id == returnId && b.issued) {
                            b.issued = false;
                            System.out.println("Book Returned Successfully!");
                            break;
                        }
                    }
                    break;

                case 4:
                    System.out.println("User logged out.");
                    break;
            }
        } while (choice != 4);
    }

    static void viewBooks() {
        System.out.println("\nAvailable Books:");
        for (Book b : books) {
            System.out.println("ID: " + b.id +
                    ", Name: " + b.name +
                    ", Issued: " + b.issued);
        }
    }
}
