package com.example.java_final_project.controller;

import com.example.java_final_project.model.FavoriteMovie;
import com.example.java_final_project.repository.FavoriteMovieRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/favorites")
public class FavoriteController {

    private final FavoriteMovieRepository favoriteRepo;

    public FavoriteController(FavoriteMovieRepository favoriteRepo) {
        this.favoriteRepo = favoriteRepo;
    }

    @PostMapping("/add/{tmdbId}")
    public String addFavorite(@PathVariable Long tmdbId,
                              @RequestParam String title,
                              @RequestParam String posterPath,
                              @RequestParam(required = false) String from) {
        if (!favoriteRepo.existsByTmdbId(tmdbId)) {
            FavoriteMovie fav = new FavoriteMovie();
            fav.setTmdbId(tmdbId);
            fav.setTitle(title);
            fav.setPosterPath(posterPath);
            favoriteRepo.save(fav);
        }
        if ("details".equals(from)) {
            return "redirect:/movie/" + tmdbId;
        }
        return "redirect:/favorites";
    }

    @PostMapping("/remove/{tmdbId}")
    public String removeFavorite(@PathVariable Long tmdbId,
                                 @RequestParam(required = false) String from) {
        if (favoriteRepo.existsByTmdbId(tmdbId)) {
            favoriteRepo.deleteByTmdbId(tmdbId);
        }
        if ("details".equals(from)) {
            return "redirect:/movie/" + tmdbId;
        }
        return "redirect:/favorites";
    }

    @GetMapping
    public String viewFavorites(org.springframework.ui.Model model) {
        model.addAttribute("favorites", favoriteRepo.findAll());
        return "favorites";
    }
}
