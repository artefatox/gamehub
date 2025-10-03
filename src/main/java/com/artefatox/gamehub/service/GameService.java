package com.artefatox.gamehub.service;

import com.artefatox.gamehub.dto.GameFilter;
import com.artefatox.gamehub.dto.GameRequest;
import com.artefatox.gamehub.dto.GameResponse;
import com.artefatox.gamehub.entity.Game;
import com.artefatox.gamehub.mapper.GameMapper;
import com.artefatox.gamehub.repository.GameRepository;
import com.artefatox.gamehub.repository.GameSpecifications;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class GameService {

    private final GameRepository repository;
    private final GameMapper mapper;

    public GameResponse create(GameRequest request) {
        Game game = mapper.toEntity(request);
        Game saved = repository.save(game);
        return mapper.toResponse(saved);
    }

    public Page<GameResponse> listAll(GameFilter filter, Pageable pageable) {
        Game game = new Game();
        game.setTitle(filter.getTitle());
        game.setDeveloper(filter.getDeveloper());
//
//        ExampleMatcher matcher = ExampleMatcher.matching()
//                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING)
//                .withIgnoreCase();
//
//        Example<Game> example = Example.of(game, matcher);


        Specification<Game> spec = GameSpecifications.byTitle(filter.getTitle())
                .and(GameSpecifications.byDate("releaseDate", filter.getStartDate(), filter.getEndDate()))
                .and(GameSpecifications.byCategory(filter.getCategory()));

        Page<Game> page = repository.findAll(spec, pageable);
        return page.map(mapper::toResponse);
    }

    public GameResponse getById(Long id) {
        Optional<Game> optional = repository.findById(id);
        if(optional.isEmpty()) {
            throw new RuntimeException("Game not Found");
        }
        return mapper.toResponse(optional.get());
    }

}
