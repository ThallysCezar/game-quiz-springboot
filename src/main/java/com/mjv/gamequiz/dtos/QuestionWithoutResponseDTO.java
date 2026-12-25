package com.mjv.gamequiz.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class QuestionWithoutResponseDTO {


    private Long id;
    private ThemeDTO theme;
    private String answer;

    private List<QuestionChoicesDTO> alternativeDTOList;

}
