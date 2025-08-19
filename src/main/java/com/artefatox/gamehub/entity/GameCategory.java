package com.artefatox.gamehub.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.stream.Stream;

@Getter
@AllArgsConstructor
public enum GameCategory {

    ARCADE(1, "Arcade"),
    ACTION_ADVENTURE(2, "Ação-Aventura"),
    ACTION(3, "Ação"),
    ADVENTURE(4, "Aventura"),
    RPG(5, "RPG"),
    FPS(6, "FPS"),
    STRATEGY(7, "Estratégia"),
    SIMULATION(8, "Simulação"),
    PUZZLE(9, "Quebra-cabeça"),
    PLATFORMER(10, "Plataforma"),
    SPORTS(11, "Esportes"),
    FIGHTING(12, "Luta"),
    SURVIVAL_HORROR(13, "Terror de Sobrevivência"),
    BATTLE_ROYALE(14, "Battle Royale"),
    RHYTHM(15, "Ritmo"),
    INDIE(16, "Indie"),
    BEAT_EM_UP(17, "Beat 'em up"),
    STEALTH(18, "Furtividade");

    private final Integer code;
    private final String portugueseName;

    public static GameCategory ofCode(int code) {
        return Stream.of(GameCategory.values())
                .filter(item -> item.getCode().equals(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Game genre code " + code + " not found"));
    }

}
