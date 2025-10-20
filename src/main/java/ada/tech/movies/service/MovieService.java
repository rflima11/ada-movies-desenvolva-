package ada.tech.movies.service;

import ada.tech.movies.model.Movie;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieService {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Movie> findMoviesWithDynamicFilters(
            String title,
            String imageUrl,
            String description,
            String releaseDate,
            String genre) {

        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Movie> criteriaQuery = criteriaBuilder.createQuery(Movie.class);
        Root<Movie> movieRoot = criteriaQuery.from(Movie.class);

        List<Predicate> predicates = new ArrayList<>();

        // Filtro por título (busca parcial, case-insensitive)
        if (title != null && !title.trim().isEmpty()) {
            predicates.add(criteriaBuilder.like(
                criteriaBuilder.lower(movieRoot.get("title")),
                "%" + title.toLowerCase() + "%"
            ));
        }

        // Filtro por imageUrl (busca parcial, case-insensitive)
        if (imageUrl != null && !imageUrl.trim().isEmpty()) {
            predicates.add(criteriaBuilder.like(
                criteriaBuilder.lower(movieRoot.get("imageUrl")),
                "%" + imageUrl.toLowerCase() + "%"
            ));
        }

        // Filtro por descrição (busca parcial, case-insensitive)
        if (description != null && !description.trim().isEmpty()) {
            predicates.add(criteriaBuilder.like(
                criteriaBuilder.lower(movieRoot.get("description")),
                "%" + description.toLowerCase() + "%"
            ));
        }

        // Filtro por data de lançamento (busca exata)
        if (releaseDate != null && !releaseDate.trim().isEmpty()) {
            predicates.add(criteriaBuilder.equal(movieRoot.get("releaseDate"), releaseDate));
        }

        // Filtro por gênero (busca parcial, case-insensitive)
        if (genre != null && !genre.trim().isEmpty()) {
            predicates.add(criteriaBuilder.like(
                criteriaBuilder.lower(movieRoot.get("genre")),
                "%" + genre.toLowerCase() + "%"
            ));
        }

        // Aplica todos os predicados com AND
        if (!predicates.isEmpty()) {
            criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[0])));
        }

        return entityManager.createQuery(criteriaQuery).getResultList();
    }
}
