import java.util.ArrayList;

public class Inventory {

    private ArrayList<Book> mainInventory = new ArrayList<>();
    private ArrayList<Book> lendingInventory = new ArrayList<>();

    // Add a book to the main inventory
    public void addBook(Book book) {
        mainInventory.add(book);
        System.out.println("Book added to the library.");
    }

    // Borrow a book by ID
    public void borrowBook(int id) {
        for (Book b : mainInventory) {
            if (b.getId() == id) {
                lendingInventory.add(b);
                mainInventory.remove(b);
                System.out.println("Book successfully borrowed.");
                return;
            }
        }
        System.out.println("Book not found or already borrowed.");
    }

    // Return a book by ID
    public void returnBook(int id) {
        for (Book b : lendingInventory) {
            if (b.getId() == id) {
                mainInventory.add(b);
                lendingInventory.remove(b);
                System.out.println("Book successfully returned.");
                return;
            }
        }
        System.out.println("Error: Book not found in lending inventory.");
    }

    // Print all books in main inventory
    public void printAll() {
        if (mainInventory.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        for (Book b : mainInventory) {
            b.printBookInfo();
        }
    }

    // Search by title (case-insensitive, partial match)
    public void searchByTitle(String title) {
        boolean found = false;

        for (Book b : mainInventory) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                b.printBookInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching book found.");
        }
    }

    // Optional helper
    public int getMainInventoryCount() {
        return mainInventory.size();
    }
}
