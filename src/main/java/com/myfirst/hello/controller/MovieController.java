package com.myfirst.hello.controller;


import com.myfirst.hello.Services.MovieService;
import com.myfirst.hello.models.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movie")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovies()
    {
        return movieService.getAllMovies();
    }
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Movie>> findMovieByGenre(@PathVariable String genre)
    {
        return movieService.findMovieByGenre(genre);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addMovie(@RequestBody Movie movie)
    {
        return movieService.addMovie(movie);
    }
    @DeleteMapping("/delete/{title}")
    public String deleteMovie(@PathVariable String title)
    {
        return movieService.deleteMovie(title);
    }
    
}
