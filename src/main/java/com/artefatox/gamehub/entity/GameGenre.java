package com.artefatox.gamehub.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.stream.Stream;

@Getter
@AllArgsConstructor
public enum GameGenre {

    ARCADE(101, "Arcade"),
    ACTION_ADVENTURE(102, "Ação-Aventura"),
    ACTION(103, "Ação"),
    ADVENTURE(104, "Aventura"),
    RPG(105, "RPG"),
    FPS(106, "FPS"),
    STRATEGY(107, "Estratégia"),
    SIMULATION(108, "Simulação"),
    PUZZLE(109, "Quebra-cabeça"),
    PLATFORMER(110, "Plataforma"),
    SPORTS(111, "Esportes"),
    FIGHTING(112, "Luta"),
    SURVIVAL_HORROR(113, "Terror de Sobrevivência"),
    BATTLE_ROYALE(114, "Battle Royale"),
    RHYTHM(115, "Ritmo"),
    INDIE(116, "Indie"),
    BEAT_EM_UP(117, "Beat 'em up"),
    STEALTH(118, "Furtividade");

    private final Integer code;
    private final String portugueseName;

    public static GameGenre ofCode(int code) {
        return Stream.of(GameGenre.values())
                .filter(item -> item.getCode().equals(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Game genre code " + code + " not found"));
    }

}
