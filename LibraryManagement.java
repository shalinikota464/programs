
import java.util.Scanner;

class Book {

    private int bookId;
    private String bookName;
    private String author;
    private boolean issued;

    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.issued = false;
    }

    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);

        if (issued) {
            System.out.println("Status: Issued");
        } else {
            System.out.println("Status: Available");
        }
    }

    void issueBook() {
        if (!issued) {
            issued = true;
            System.out.println("Book issued successfully");
        } else {
            System.out.println("Book is already issued");
        }
    }

    void returnBook() {
        if (issued) {
            issued = false;
            System.out.println("Book returned successfully");
        } else {
            System.out.println("Book was not issued");
        }
    }
}

class LibraryManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        Book b = new Book(id, name, author);

        int choice;

        do {
            System.out.println("\n1. Display Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    b.displayBook();
                    break;

                case 2:
                    b.issueBook();
                    break;

                case 3:
                    b.returnBook();
                    break;

                case 4:
                    System.out.println("Thank you");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}
