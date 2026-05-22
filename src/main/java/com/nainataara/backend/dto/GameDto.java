package com.nainataara.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GameDto {
    private String id;
    private String title;
    private String category;
    private String description;
    private String type;
    private String difficulty;
    private List<String> tags;
}
