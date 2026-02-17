package com.example.MovieReviews.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "movies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private int year;
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> genre;
    private String director;
    private String poster;
    private double rating;
    @Column(length = 1000)
    private String description;

    @Transient // not stored, but populated manually
    private List<Review> reviews;
}
