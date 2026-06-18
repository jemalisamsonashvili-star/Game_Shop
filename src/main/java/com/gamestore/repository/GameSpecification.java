package com.gamestore.repository;

import com.gamestore.dto.request.GameFilterRequest;
import com.gamestore.entity.Game;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class GameSpecification {

    public static Specification<Game> build(GameFilterRequest filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.isTrue(root.get("isActive")));

            if (StringUtils.hasText(filter.getSearch())) {
                String searchPattern = "%" + filter.getSearch().toLowerCase() + "%";
                Predicate titleMatch = cb.like(cb.lower(root.get("title")), searchPattern);
                Predicate descMatch = cb.like(cb.lower(root.get("shortDescription")), searchPattern);
                predicates.add(cb.or(titleMatch, descMatch));
            }

            if (filter.getCategoryId() != null) {
                predicates.add(cb.equal(root.join("categories").get("id"), filter.getCategoryId()));
            }
            if (filter.getPlatformId() != null) {
                predicates.add(cb.equal(root.join("platforms").get("id"), filter.getPlatformId()));
            }
            if (filter.getDeveloperId() != null) {
                predicates.add(cb.equal(root.get("developer").get("id"), filter.getDeveloperId()));
            }
            if (filter.getPublisherId() != null) {
                predicates.add(cb.equal(root.get("publisher").get("id"), filter.getPublisherId()));
            }

            if (filter.getMinPrice() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), filter.getMinPrice()));
            }
            if (filter.getMaxPrice() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), filter.getMaxPrice()));
            }

            if (filter.getMinRating() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("averageRating"), filter.getMinRating()));
            }

            if (Boolean.TRUE.equals(filter.getFeatured())) {
                predicates.add(cb.isTrue(root.get("isFeatured")));
            }

            if (Boolean.TRUE.equals(filter.getOnSale())) {
                predicates.add(cb.greaterThan(root.get("discountPercent"), 0));
            }

            if (filter.getReleaseYear() != null) {
                predicates.add(cb.equal(
                        cb.function("year", Integer.class, root.get("releaseDate")),
                        filter.getReleaseYear()
                ));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
