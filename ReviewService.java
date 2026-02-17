package com.example.MovieReviews.Service;

import com.example.MovieReviews.Model.Review;
import com.example.MovieReviews.Repositary.ReviewRepositary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepositary reviewRepositary;

    // Get all reviews for a specific movie
    public List<Review> getReviewsByMovieId(Long movieId) {
        return reviewRepositary.findByMovieId(movieId);
    }

    // Add a new review
    public Review addReview(Review review) {
        return reviewRepositary.save(review);
    }

    // Get a review by its ID
    public Optional<Review> getReviewById(String id) {
        return reviewRepositary.findById(id);
    }

    // Delete a review by its ID
    public void deleteReview(String id) {
        reviewRepositary.deleteById(id);
    }
}
