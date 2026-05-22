package com.nainataara.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationDataDto {
    private List<ExerciseDto> exercises;
    private List<GameDto> games;
}
