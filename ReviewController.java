package com.example.MovieReviews.Controller;
import com.example.MovieReviews.Model.Review;
import com.example.MovieReviews.Repositary.ReviewRepositary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.transaction.Transactional;
import java.util.List;
@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "http://localhost:5173")
public class ReviewController {
    @Autowired
    private ReviewRepositary reviewRepo;
    // ✅ Add review (this is where you paste your snippet)
    @Transactional
    @PostMapping("/{movieId}/reviews")
    public ResponseEntity<Review> addReview(@PathVariable Long movieId, @RequestBody Review review) {
        System.out.println("DEBUG: Received review for movieId = " + movieId);
        review.setMovieId(movieId);
        Review saved = reviewRepo.save(review);
        System.out.println("DEBUG: Saved review with ID = " + saved.getId());
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    //
    @GetMapping("/{movieId}/reviews")
    public ResponseEntity<List<Review>> getReviewsByMovie(@PathVariable Long movieId) {
        System.out.println("DEBUG: Fetching reviews for movieId = " + movieId);
        List<Review> reviews = reviewRepo.findByMovieId(movieId);
        return new ResponseEntity<>(reviews, HttpStatus.OK);
    }
    // Optional: fetch all reviews for debugging
    @GetMapping("/reviews/all")
    public ResponseEntity<List<Review>> getAllReviews() {
        return new ResponseEntity<>(reviewRepo.findAll(), HttpStatus.OK);
    }
}
