package com.artefatox.gamehub.dto;

import com.artefatox.gamehub.entity.GameCategory;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class GameResponse {

    private Long id;
    private String title;
    private GameCategory category;
    private LocalDate releaseDate;
    private String developer;

}
