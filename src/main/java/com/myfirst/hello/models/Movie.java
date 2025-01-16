package com.myfirst.hello.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "movies")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private long year;
    private float rating;
    private String genre;
    public Movie() {

    }
    public Movie(String title, String description, long year, float rating, String genre) {
        this.title = title;
        this.description = description;
        this.year = year;
        this.rating = rating;
        this.genre = genre;
    }
}
