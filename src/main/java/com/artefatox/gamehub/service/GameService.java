package com.artefatox.gamehub.service;

import com.artefatox.gamehub.dto.GameRequest;
import com.artefatox.gamehub.dto.GameResponse;
import com.artefatox.gamehub.entity.Game;
import com.artefatox.gamehub.mapper.GameMapper;
import com.artefatox.gamehub.repository.GameRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    public Page<GameResponse> listAll(Pageable pageable) {
        Page<Game> page = repository.findAll(pageable);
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
