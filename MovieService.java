package com.example.MovieReviews.Service;

import com.example.MovieReviews.Model.Movie;
import com.example.MovieReviews.Model.Review;
import com.example.MovieReviews.Repositary.MovieRepositary;
import com.example.MovieReviews.Repositary.ReviewRepositary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieRepositary movieRepo;

    @Autowired
    private ReviewRepositary reviewRepo;

    // Get all movies
    public List<Movie> getAllMovies() {
        return movieRepo.findAll();
    }

    // Get movie by ID (with reviews)
    public Optional<Movie> getMovieById(Long id) {
        Optional<Movie> movieOpt = movieRepo.findById(id);
        movieOpt.ifPresent(movie -> {
            List<Review> reviews = reviewRepo.findByMovieId(movie.getId());
            movie.setReviews(reviews);
        });
        return movieOpt;
    }

    // Get by title
    public Movie getMovieByTitle(String title) {
        return movieRepo.findByTitle(title);
    }

    // Add movie
    public Movie addMovie(Movie movie) {
        return movieRepo.save(movie);
    }

    // Update movie
    public Movie updateMovie(Long id, Movie movie) {
        return movieRepo.findById(id)
                .map(existing -> {
                    existing.setTitle(movie.getTitle());
                    existing.setYear(movie.getYear());
                    existing.setGenre(movie.getGenre());
                    existing.setDirector(movie.getDirector());
                    existing.setPoster(movie.getPoster());
                    existing.setRating(movie.getRating());
                    existing.setDescription(movie.getDescription());
                    return movieRepo.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Invalid movie ID: " + id));
    }

    // Delete movie
    public void deleteMovie(Long id) {
        movieRepo.deleteById(id);
    }
}
