package com.artefatox.gamehub.mapper;

import com.artefatox.gamehub.dto.GameRequest;
import com.artefatox.gamehub.dto.GameResponse;
import com.artefatox.gamehub.entity.Game;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

import java.util.List;

@Mapper
public interface GameMapper {

    Game toEntity(GameRequest request);

    GameResponse toResponse(Game game);

    List<GameResponse> toResponse(Page<GameResponse> games);

}
