package ada.tech.movies.controller;

import ada.tech.movies.model.Movie;
import ada.tech.movies.repository.MovieRepository;
import ada.tech.movies.spec.MovieSpecification;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieRepository movieRepository;

    public MovieController(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @GetMapping
    public List<Movie> getMovies(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String genre,
            @RequestParam(name = "release_date", required = false) String releaseDate,
            @RequestParam(name = "image_url", required = false) String imageUrl,
            @RequestParam(required = false) String description
    ) {

        Specification<Movie> spec = MovieSpecification.findByCriteria(
                title, genre, releaseDate, imageUrl, description
        );

        return movieRepository.findAll(spec);
    }

    @PostMapping
    public void create(@RequestBody Movie movie) {
        movieRepository.save(movie);
    }


}

