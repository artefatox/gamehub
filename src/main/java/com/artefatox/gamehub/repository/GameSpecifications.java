package com.artefatox.gamehub.repository;

import com.artefatox.gamehub.entity.Game;
import com.artefatox.gamehub.entity.GameCategory;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class GameSpecifications {

    public static Specification<Game> byTitle(String title) {
        return (root, query, builder) -> {
            if(title != null && !title.isEmpty()) {
                return builder.like(builder.lower(root.get("title")), "%" + title.toLowerCase() + "%");
            }
            return builder.conjunction();
        };
    }

    public static Specification<Game> byDate(String field, LocalDate start, LocalDate end) {
        return (root, query, builder) -> {
          if(field != null && !field.isEmpty() && start != null && end != null) {
              return builder.between(root.get(field), start, end);
          }
            return builder.conjunction();

        };
    }

    public static Specification<Game> byCategory(GameCategory category) {
        return (root, query, builder) -> {
            if(category != null) {
                return builder.equal(root.get("category"), category);
            }
            return builder.conjunction();
        };
    }
}
