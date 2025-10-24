package Library;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;

    // Constructor
    public Library() {
        books = new ArrayList<>();
    }

    // Add a book to the library
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added: " + book);
    }

    // Remove a book by title
    public void removeBook(String title) {
        Book toRemove = null;
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                toRemove = book;
                break;
            }
        }

        if (toRemove != null) {
            books.remove(toRemove);
            System.out.println("Removed: " + toRemove);
        } else {
            System.out.println("Book not found: " + title);
        }
    }

    // Display all books
    public void displayBooks() {
        System.out.println("\nLibrary Collection:");
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            for (Book book : books) {
                System.out.println(" - " + book);
            }
        }
    }
}
