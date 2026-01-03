import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String name;
    boolean issued;

    Book(String name) {
        this.name = name;
        this.issued = false;
    }
}

public class LibraryManagementSystem {
    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> issueBook();
                case 4 -> returnBook();
                case 5 -> System.exit(0);
            }
        }
    }

    static void addBook() {
        System.out.print("Enter book name: ");
        books.add(new Book(sc.nextLine()));
        System.out.println("Book added");
    }

    static void viewBooks() {
        for (Book b : books) {
            System.out.println(b.name + " | Issued: " + b.issued);
        }
    }

    static void issueBook() {
        System.out.print("Enter book name: ");
        String name = sc.nextLine();
        for (Book b : books) {
            if (b.name.equalsIgnoreCase(name) && !b.issued) {
                b.issued = true;
                System.out.println("Book issued");
                return;
            }
        }
        System.out.println("Book not available");
    }

    static void returnBook() {
        System.out.print("Enter book name: ");
        String name = sc.nextLine();
        for (Book b : books) {
            if (b.name.equalsIgnoreCase(name) && b.issued) {
                b.issued = false;
                System.out.println("Book returned");
                return;
            }
        }
        System.out.println("Book not found");
    }
}
