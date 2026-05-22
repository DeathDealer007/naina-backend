package com.nainataara.backend.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendRequest {
    
    @NotEmpty(message = "Symptoms list cannot be empty")
    private List<String> symptoms;
    
    private Integer limit;
}
