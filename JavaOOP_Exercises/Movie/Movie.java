package Movie;

import java.util.ArrayList;

public class Movie {
    private String title;
    private String director;
    private ArrayList<String> actors;
    private ArrayList<String> reviews;

    public Movie(String title, String director) {
        this.title = title;
        this.director = director;
        this.actors = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    // Add an actor
    public void addActor(String actor) {
        if (!actors.contains(actor)) {
            actors.add(actor);
        }
    }

    // Add a review
    public void addReview(String review) {
        reviews.add(review);
    }

    // Get all reviews
    public ArrayList<String> getReviews() {
        return reviews;
    }

    // Display movie details
    public void displayInfo() {
        System.out.println("Movie: " + title);
        System.out.println("Director: " + director);
        System.out.println("Actors:");
        for (String actor : actors) {
            System.out.println(" - " + actor);
        }
        System.out.println("Reviews:");
        if (reviews.isEmpty()) {
            System.out.println(" No reviews yet.");
        } else {
            for (String review : reviews) {
                System.out.println(" * " + review);
            }
        }
    }
}
