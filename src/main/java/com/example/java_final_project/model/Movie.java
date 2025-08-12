package com.example.java_final_project.model;

import lombok.Data;

@Data
public class Movie {
    private Long id;
    private String title;
    private String overview;
    private String posterPath;
    private String releaseDate;
    private Double voteAverage;
}
