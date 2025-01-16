package com.myfirst.hello.Services;

import com.myfirst.hello.Repository.MovieRepository;
import com.myfirst.hello.models.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public ResponseEntity<List<Movie>> getAllMovies() {
        try {
            return new ResponseEntity<>(movieRepository.findAll(), HttpStatus.OK);
        }catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Movie>> findMovieByGenre(String genre) {
        try {
            return new ResponseEntity<>(movieRepository.findMovieByGenre(genre), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addMovie(Movie movie)
    {
        movieRepository.save(movie);
        return new ResponseEntity<>("Movie added successfully", HttpStatus.CREATED);
    }

    public String deleteMovie(String title)
    {
        Movie m = movieRepository.findMovieByTitle(title).stream().findFirst().orElse(null);
        movieRepository.delete(m);
        return "Movie deleted successfully";
    }
}