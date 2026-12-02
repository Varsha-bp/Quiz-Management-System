package com.examly.springapp.dto;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
@Data
public class QuizAttemptDTO {
    private Long id;
    @NotNull(message = "Quiz ID is required")
    private Long quizId;
    @NotBlank(message = "Student name is required")
    private String studentName;
    private Integer score;
    private Integer totalQuestions;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime completedAt;
    @NotEmpty(message = "Answers are required")
    @Valid
    private List<AnswerDTO> answers;
}