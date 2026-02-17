package com.example.MovieReviews.Repositary;

import com.example.MovieReviews.Model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepositary extends JpaRepository<Movie, Long> {
    Movie findByTitle(String title);
}
