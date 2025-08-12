package com.example.java_final_project.service;

import com.example.java_final_project.model.Movie;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class TmdbService {

    @Value("${tmdb.api-key}")
    private String apiKey;

    @Value("${tmdb.base-url}")
    private String baseUrl;

    @Value("${tmdb.image-base-url}")
    private String imageBaseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<Movie> getTrendingMovies() {
        String url = String.format("%s/trending/movie/week?api_key=%s", baseUrl, apiKey);
        Map<String, Object> response = restTemplate.getForObject(url, Map.class);
        return parseMovies(response);
    }

    public List<Movie> searchMovies(String query) {
        String url = String.format("%s/search/movie?api_key=%s&query=%s", baseUrl, apiKey, query);
        Map<String, Object> response = restTemplate.getForObject(url, Map.class);
        return parseMovies(response);
    }

    public Movie getMovieDetails(Long movieId) {
        String url = String.format("%s/movie/%d?api_key=%s", baseUrl, movieId, apiKey);
        Map<String, Object> response = restTemplate.getForObject(url, Map.class);
        return parseMovie(response);
    }

    private List<Movie> parseMovies(Map<String, Object> response) {
        return ((List<Map<String, Object>>) response.get("results")).stream().map(this::parseMovie).toList();
    }

    private Movie parseMovie(Map<String, Object> data) {
        Movie movie = new Movie();
        movie.setId(((Number) data.get("id")).longValue());
        movie.setTitle((String) data.get("title"));
        movie.setOverview((String) data.get("overview"));
        movie.setPosterPath(imageBaseUrl + data.get("poster_path"));
        movie.setReleaseDate((String) data.get("release_date"));
        movie.setVoteAverage(data.get("vote_average") != null ? ((Number) data.get("vote_average")).doubleValue() : null);
        return movie;
    }
}
