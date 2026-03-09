import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Inventory inventory = new Inventory();
        Scanner scanner = new Scanner(System.in);

        int choice = 0;

        while (choice != 6) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search by Title");
            System.out.println("5. Print All Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // clear buffer

                switch (choice) {

                    case 1:
                        try {
                            System.out.print("Enter Book ID: ");
                            int id = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Enter Title: ");
                            String title = scanner.nextLine();

                            System.out.print("Enter Author: ");
                            String author = scanner.nextLine();

                            System.out.print("Enter ISBN: ");
                            String isbn = scanner.nextLine();

                            System.out.print("Enter Number of Pages: ");
                            int pages = scanner.nextInt();

                            Book newBook = new Book(id, title, author, isbn, pages);
                            inventory.addBook(newBook);

                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. Please enter correct values.");
                            scanner.nextLine();
                        }
                        break;

                    case 2:
                        System.out.print("Enter Book ID to borrow: ");
                        int borrowId = scanner.nextInt();
                        inventory.borrowBook(borrowId);
                        break;

                    case 3:
                        System.out.print("Enter Book ID to return: ");
                        int returnId = scanner.nextInt();
                        inventory.returnBook(returnId);
                        break;

                    case 4:
                        System.out.print("Enter title to search: ");
                        String searchTitle = scanner.nextLine();
                        inventory.searchByTitle(searchTitle);
                        break;

                    case 5:
                        inventory.printAll();
                        break;

                    case 6:
                        System.out.println("Exiting the program. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option. Please try again.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}
