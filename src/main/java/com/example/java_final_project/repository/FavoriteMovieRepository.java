package com.example.java_final_project.repository;

import com.example.java_final_project.model.FavoriteMovie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FavoriteMovieRepository extends JpaRepository<FavoriteMovie, Long> {
    boolean existsByTmdbId(Long tmdbId);
    void deleteByTmdbId(Long tmdbId);
}
