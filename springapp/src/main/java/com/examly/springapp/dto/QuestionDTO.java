package com.examly.springapp.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import java.util.List;
@Data
public class QuestionDTO {
    private Long id;
    @NotBlank(message = "Question text is required")
    private String questionText;
    @NotBlank(message = "Question type is required")
    private String questionType;
    @NotEmpty(message = "Options are required")
    @Valid
    private List<OptionDTO> options;
    private Long quizId;
}