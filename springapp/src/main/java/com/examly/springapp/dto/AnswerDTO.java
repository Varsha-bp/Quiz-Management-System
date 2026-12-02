package com.examly.springapp.dto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
@Data
public class AnswerDTO {
    private Long id;
    @NotNull(message = "Question ID is required")
    private Long questionId;
    @NotNull(message = "Selected option ID is required")
    private Long selectedOptionId;
    private Long quizAttemptId;
}