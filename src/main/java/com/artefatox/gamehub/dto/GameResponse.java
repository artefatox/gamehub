package com.artefatox.gamehub.dto;

import com.artefatox.gamehub.entity.GameGenre;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class GameResponse {

    private Long id;
    private String title;
    private GameGenre genre;
    private LocalDate releaseDate;
    private String developer;

}
