package ada.tech.movies.spec;

import ada.tech.movies.model.Movie;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class MovieSpecification {

    public static Specification<Movie> findByCriteria(
            String title,
            String genre,
            String releaseDate,
            String imageUrl,
            String description
    ) {

        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (StringUtils.hasText(title)) {
                predicates.add(cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%"));
            }

            if (StringUtils.hasText(genre)) {
                predicates.add(cb.equal(root.get("genre"), genre));
            }

            if (StringUtils.hasText(releaseDate)) {
                predicates.add(cb.equal(root.get("releaseDate"), releaseDate));
            }

            if (StringUtils.hasText(imageUrl)) {
                predicates.add(cb.equal(root.get("imageUrl"), imageUrl));
            }

            if (StringUtils.hasText(description)) {
                predicates.add(cb.like(cb.lower(root.get("description")), "%" + description.toLowerCase() + "%"));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}