package Book;

public class Book {
    private String title;
    private String author;
    private String isbn;

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // Getters (optional setters can be added if needed)
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getISBN() {
        return isbn;
    }

    // ToString for display
    @Override
    public String toString() {
        return "\"" + title + "\" by " + author + " (BookNumber: " + isbn + ")";
    }

    // Equality based on ISBN
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Book) {
            return this.isbn.equals(((Book) obj).isbn);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return isbn.hashCode();
    }
}
