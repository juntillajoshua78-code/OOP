package Library;

public class LibraryMain {
    public static void main(String[] args) {
        Library library = new Library();

        // Create books
        Book book1 = new Book("1984", "George Orwell");
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee");
        Book book3 = new Book("The Great Gatsby", "F. Scott Fitzgerald");

        // Add books
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Display books
        library.displayBooks();

        // Remove a book
        library.removeBook("1984");

        // Try removing a non-existent book
        library.removeBook("Moby Dick");

        // Display updated collection
        library.displayBooks();
    }
}
