package com.example.MovieReviews.Repositary;

import com.example.MovieReviews.Model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepositary extends JpaRepository<Review, String> {
    List<Review> findByMovieId(Long movieId);
}
