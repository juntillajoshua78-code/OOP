package Book;

import java.util.ArrayList;

public class BookManager {
    private ArrayList<Book> books;

    // Constructor
    public BookManager() {
        books = new ArrayList<>();
    }

    // Add a book
    public void addBook(Book book) {
        if (!books.contains(book)) {
            books.add(book);
            System.out.println("Book added: " + book);
        } else {
            System.out.println("Book already exists: " + book);
        }
    }

    // Remove a book by ISBN
    public void removeBookByISBN(String isbn) {
        Book toRemove = null;
        for (Book book : books) {
            if (book.getISBN().equals(isbn)) {
                toRemove = book;
                break;
            }
        }

        if (toRemove != null) {
            books.remove(toRemove);
            System.out.println("Book removed: " + toRemove);
        } else {
            System.out.println("No book found with ISBN: " + isbn);
        }
    }

    // Display all books
    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in collection.");
        } else {
            System.out.println("\nBooks in Collection:");
            for (Book book : books) {
                System.out.println(" - " + book);
            }
        }
    }
}
