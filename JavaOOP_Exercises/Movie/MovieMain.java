package Movie;

public class MovieMain {
    public static void main(String[] args) {
        Movie movie = new Movie("Inception", "Christopher Nolan");

        // Add actors
        movie.addActor("Leonardo DiCaprio");
        movie.addActor("Joseph Gordon-Levitt");
        movie.addActor("Elliot Page");

        // Add reviews
        movie.addReview("Amazing plot with mind-bending twists!");
        movie.addReview("Great visuals and storytelling.");
        movie.addReview("A bit confusing but very entertaining.");

        // Display movie details including reviews
        movie.displayInfo();

        // Retrieve and print reviews separately
        System.out.println("\nAll Reviews:");
        for (String review : movie.getReviews()) {
            System.out.println("- " + review);
        }
    }
}
