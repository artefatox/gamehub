package com.artefatox.gamehub.dto;

import com.artefatox.gamehub.entity.GameGenre;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class GameRequest {

    private Long id;
    private String title;
    private GameGenre genre;
    private LocalDate releaseDate;
    private String developer;

}
