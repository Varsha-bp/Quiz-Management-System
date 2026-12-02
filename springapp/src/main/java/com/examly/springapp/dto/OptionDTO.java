package com.examly.springapp.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
@Data
public class OptionDTO {
    private Long id;
    @NotBlank(message = "Option text is required")
    private String optionText;
    @NotNull(message = "isCorrect field is required")
    private Boolean isCorrect;
    private Long questionId;
}