import java.util.Scanner;

class Movie {
    private String movieTitle;
    private String director;
    private double rating;

    public Movie() {
        this.movieTitle = "";
        this.director = "";
        this.rating = 0;
    }

    public Movie(String movieTitle, String director, double rating) {
        this.movieTitle = movieTitle;
        this.director = director;
        this.rating = rating;
    }

    public void updateRating(double newRating) {
        this.rating = newRating;
    }

    public boolean isRecommended() {
        return rating >= 7.5;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getDirector() {
        return director;
    }

    public double getRating() {
        return rating;
    }
}

public class MovieTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of movies: ");
        int n = input.nextInt();

        Movie[] movies = new Movie[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nMovie " + (i + 1) + ":");
            input.nextLine();
            System.out.print("Title: ");
            String title = input.nextLine();
            System.out.print("Director: ");
            String director = input.nextLine();

            double rating;
            do {
                System.out.print("Rating (0-10): ");
                rating = input.nextDouble();
            } while (rating < 0 || rating > 10);

            movies[i] = new Movie(title, director, rating);
        }

        System.out.print("\nEnter the movie number (1-" + n + ") to update its rating: ");
        int index = input.nextInt() - 1;

        if (index >= 0 && index < n) {
            double newRating;
            do {
                System.out.print("Enter the new rating (0-10): ");
                newRating = input.nextDouble();
            } while (newRating < 0 || newRating > 10);
            movies[index].updateRating(newRating);
        } else {
            System.out.println("Invalid movie number. No update applied.");
        }

        System.out.println("\n--- Movie Information ---");
        for (int i = 0; i < n; i++) {
            Movie m = movies[i];
            System.out.println("Title: " + m.getMovieTitle()
                    + " | Director: " + m.getDirector()
                    + " | Rating: " + m.getRating()
                    + " | Recommended: " + (m.isRecommended() ? "Yes" : "No"));
        }

        input.close();
    }
}
