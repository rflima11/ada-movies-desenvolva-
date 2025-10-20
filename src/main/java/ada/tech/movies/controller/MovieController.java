package ada.tech.movies.controller;

import ada.tech.movies.model.Movie;
import ada.tech.movies.repository.MovieRepository;
import ada.tech.movies.service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieRepository movieRepository;
    private final MovieService movieService;

    public MovieController(MovieRepository movieRepository, MovieService movieService) {
        this.movieRepository = movieRepository;
        this.movieService = movieService;
    }

    @GetMapping
    public List<Movie> getMovies(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String imageUrl,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String releaseDate,
            @RequestParam(required = false) String genre) {
        
        // Se nenhum filtro foi fornecido, retorna todos os filmes
        if (title == null && imageUrl == null && description == null && releaseDate == null && genre == null) {
            return movieRepository.findAll();
        }
        
        // Usa o serviço JPA com CriteriaBuilder para filtros dinâmicos
        return movieService.findMoviesWithDynamicFilters(title, imageUrl, description, releaseDate, genre);
    }

    @PostMapping
    public void create(@RequestBody Movie movie) {
        movieRepository.save(movie);
    }


}

