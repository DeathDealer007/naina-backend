package com.nainataara.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExerciseDto {
    private String id;
    private String title;
    private String category;
    private String description;
    private String duration;
    private List<String> steps;
    private List<String> tags;
}
