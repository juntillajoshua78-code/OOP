package Library;

public class Book {
    private String title;
    private String author;

    // Constructor
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    // toString for display
    @Override
    public String toString() {
        return "\"" + title + "\" by " + author;
    }
}
