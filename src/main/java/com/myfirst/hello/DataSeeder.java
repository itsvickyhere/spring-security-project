package com.myfirst.hello;

import com.myfirst.hello.Repository.MovieRepository;
import com.myfirst.hello.models.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private MovieRepository movieRepository;

    @Override
    public void run(String... args) throws Exception {

//        movieRepository.deleteAll();
        if(movieRepository.count() == 0)
        {
            List<Movie> movies = Arrays.asList(
                    new Movie("The Pursuit of Happyness", "A struggling salesman takes custody of his son as he begins life-changing professional endeavors.", 2006, 8.0f, "Biography"),
                    new Movie("Inception", "A thief who steals corporate secrets through dream-sharing technology is tasked to plant an idea into the mind of a CEO.", 2010, 8.8f, "Sci-Fi"),
                    new Movie("The Shawshank Redemption", "Two imprisoned men bond over a number of years, finding solace and eventual redemption.", 1994, 9.3f, "Drama"),
                    new Movie("Interstellar", "A team of explorers travel through a wormhole in space in an attempt to ensure humanity's survival.", 2014, 8.6f, "Adventure"),
                    new Movie("The Dark Knight", "Batman faces the Joker, who seeks to undermine his impact on Gotham City.", 2008, 9.0f, "Action"),
                    new Movie("12 Years a Slave", "The story of Solomon Northup, a free black man who was sold into slavery.", 2013, 8.1f, "Biography"),
                    new Movie("E.T. the Extra-Terrestrial", "A young boy befriends an extraterrestrial stranded on Earth.", 1982, 7.9f, "Sci-Fi"),
                    new Movie("Good Will Hunting", "A janitor at MIT has a gift for mathematics but needs help to find direction in life.", 1997, 8.3f, "Drama"),
                    new Movie("The Revenant", "A frontiersman fights to survive after being mauled by a bear and left for dead.", 2015, 8.0f, "Adventure"),
                    new Movie("The Avengers", "Earth's mightiest heroes must team up to stop an alien invasion.", 2012, 8.0f, "Action"),
                    new Movie("Bohemian Rhapsody", "The story of Freddie Mercury and the rise of Queen.", 2018, 7.9f, "Biography"),
                    new Movie("Arrival", "A linguist is recruited to help communicate with alien lifeforms.", 2016, 7.9f, "Sci-Fi"),
                    new Movie("The Pianist", "A Polish Jewish musician struggles to survive in Warsaw during WWII.", 2002, 8.5f, "Drama"),
                    new Movie("Cast Away", "A man stranded on a desert island struggles to survive and return to society.", 2000, 7.8f, "Adventure"),
                    new Movie("Spider-Man: No Way Home", "Spider-Man faces multiversal threats after his identity is revealed.", 2021, 8.3f, "Action")
            );
        movieRepository.saveAll(movies);
        System.out.println("Movies have been seeded");
        }
    }
}
