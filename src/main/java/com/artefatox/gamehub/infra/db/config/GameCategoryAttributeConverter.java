package com.artefatox.gamehub.infra.db.config;

import com.artefatox.gamehub.entity.GameCategory;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class GameCategoryAttributeConverter implements AttributeConverter<GameCategory, Integer> {

    @Override
    public Integer convertToDatabaseColumn(GameCategory gameCategory) {
        if(gameCategory == null) return null;
        return gameCategory.getCode();
    }

    @Override
    public GameCategory convertToEntityAttribute(Integer code) {
        if(code == null) return null;
        return GameCategory.ofCode(code);
    }
}
