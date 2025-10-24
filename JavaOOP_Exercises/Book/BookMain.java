package Book;

public class BookMain {
    public static void main(String[] args) {
        BookManager manager = new BookManager();

        // Create book instances
        Book book1 = new Book("Java Programming", "Joriz", "1234567890");
        Book book2 = new Book("Python Basics", "Kim", "0987654321");
        Book book3 = new Book("Data Structures", "EJ", "1122334455");

        // Add books
        manager.addBook(book1);
        manager.addBook(book2);
        manager.addBook(book3);

        // Try adding a duplicate
        manager.addBook(new Book("Java Programming", "Alice Smith", "1234567890"));

        // List books
        manager.listBooks();

        // Remove a book
        manager.removeBookByISBN("0987654321");

        // List again
        manager.listBooks();
    }
}

