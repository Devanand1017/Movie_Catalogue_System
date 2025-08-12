package com.example.java_final_project.controller;

import com.example.java_final_project.model.Movie;
import com.example.java_final_project.repository.FavoriteMovieRepository;
import com.example.java_final_project.service.TmdbService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MovieController {

    private final TmdbService tmdbService;
    private final FavoriteMovieRepository favoriteRepo;

    public MovieController(TmdbService tmdbService, FavoriteMovieRepository favoriteRepo) {
        this.tmdbService = tmdbService;
        this.favoriteRepo = favoriteRepo;
    }

    @GetMapping("/")
    public String home(@RequestParam(value = "query", required = false) String query, Model model) {
        if (query != null && !query.isEmpty()) {
            model.addAttribute("movies", tmdbService.searchMovies(query));
        } else {
            model.addAttribute("movies", tmdbService.getTrendingMovies());
        }
        return "index";
    }

    @GetMapping("/movie/{tmdbId}")
    public String details(@PathVariable Long tmdbId, Model model) {
        Movie movie = tmdbService.getMovieDetails(tmdbId);
        boolean isFavorite = favoriteRepo.existsByTmdbId(tmdbId);
        model.addAttribute("movie", movie);
        model.addAttribute("isFavorite", isFavorite);
        return "details";
    }
}
