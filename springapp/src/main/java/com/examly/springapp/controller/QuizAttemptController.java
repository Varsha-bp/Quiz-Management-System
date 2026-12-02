package com.examly.springapp.controller;
import com.examly.springapp.dto.QuizAttemptDTO;
import com.examly.springapp.service.QuizAttemptService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
public class QuizAttemptController {
    @Autowired
    private QuizAttemptService quizAttemptService;
    @PostMapping("/api/quiz-attempts")
    public ResponseEntity<QuizAttemptDTO> submitQuizAttempt(@Valid @RequestBody QuizAttemptDTO attemptDTO) {
        QuizAttemptDTO createdAttempt = quizAttemptService.submitQuizAttempt(attemptDTO);
        return new ResponseEntity<>(createdAttempt, HttpStatus.CREATED);
    }
    @GetMapping("/api/quizzes/{quizId}/attempts")
    public ResponseEntity<List<QuizAttemptDTO>> getQuizAttempts(@PathVariable Long quizId) {
        List<QuizAttemptDTO> attempts = quizAttemptService.getQuizAttempts(quizId);
        return ResponseEntity.ok(attempts);
    }
}