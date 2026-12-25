package com.mjv.gamequiz.mappers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mjv.gamequiz.factories.QuestionFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;

@DisplayName("Mapper de Question")
public class QuestionMapperTest {

    private final ModelMapper modelMapper = new ModelMapper();
    private final QuestionMapper sut = new QuestionMapper(
            modelMapper, new QuestionChoicesMapper(modelMapper), new ThemeMapper(modelMapper));

    @Test
    @DisplayName("A questão enviada ao jogador não deve revelar a resposta correta")
    void naoDeveRevelarRespostaCorreta() {
        final var question = QuestionFactory.createValidQuestion();

        final var json = new ObjectMapper().valueToTree(sut.toDTOWithoutResponse(question));

        Assertions.assertEquals(question.getAnswer(), json.get("answer").asText());
        Assertions.assertEquals(2, json.get("alternativeDTOList").size());
        Assertions.assertFalse(json.has("correctAlternativeID"));
        Assertions.assertFalse(json.has("response"));
        json.get("alternativeDTOList").forEach(alternativa ->
                Assertions.assertFalse(alternativa.has("itsCorrect")));
    }

}
