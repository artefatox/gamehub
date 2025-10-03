package com.artefatox.gamehub.dto;

import com.artefatox.gamehub.entity.GameCategory;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class GameFilter {

    private String title;
    private String developer;
    private LocalDate startDate;
    private LocalDate endDate;
    private GameCategory category;
}
