package com.examly.springapp.service;

import com.examly.springapp.dto.AnswerDTO;
import com.examly.springapp.dto.QuizAttemptDTO;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.*;
import com.examly.springapp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizAttemptService {

    @Autowired
    private QuizAttemptRepository quizAttemptRepository;

    @Autowired
    private QuizService quizService;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private OptionRepository optionRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @Transactional
    public QuizAttemptDTO submitQuizAttempt(QuizAttemptDTO attemptDTO) {
        Quiz quiz = quizService.findById(attemptDTO.getQuizId());

        // Calculate score
        int score = 0;
        int totalQuestions = attemptDTO.getAnswers().size();

        for (AnswerDTO answerDTO : attemptDTO.getAnswers()) {
            Question question = questionRepository.findById(answerDTO.getQuestionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Question not found"));

            Option selectedOption = optionRepository.findById(answerDTO.getSelectedOptionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Option not found"));

            if (selectedOption.getIsCorrect()) {
                score++;
            }
        }

        QuizAttempt quizAttempt = QuizAttempt.builder()
                .quiz(quiz)
                .studentName(attemptDTO.getStudentName())
                .score(score)
                .totalQuestions(totalQuestions)
                .build();

        QuizAttempt savedAttempt = quizAttemptRepository.save(quizAttempt);

        // Save answers
        List<Answer> answers = attemptDTO.getAnswers().stream()
                .map(answerDTO -> {
                    Question question = questionRepository.findById(answerDTO.getQuestionId())
                            .orElseThrow(() -> new ResourceNotFoundException("Question not found"));
                    Option selectedOption = optionRepository.findById(answerDTO.getSelectedOptionId())
                            .orElseThrow(() -> new ResourceNotFoundException("Option not found"));

                    return Answer.builder()
                            .quizAttempt(savedAttempt)
                            .question(question)
                            .selectedOption(selectedOption)
                            .build();
                })
                .collect(Collectors.toList());

        answerRepository.saveAll(answers);

        return convertToDTO(savedAttempt, attemptDTO.getAnswers());
    }

    public List<QuizAttemptDTO> getQuizAttempts(Long quizId) {
        // Verify quiz exists
        quizService.findById(quizId);

        return quizAttemptRepository.findByQuizIdOrderByIdAsc(quizId)
                .stream()
                .map(attempt -> convertToDTO(attempt, null))
                .collect(Collectors.toList());
    }

    private QuizAttemptDTO convertToDTO(QuizAttempt attempt, List<AnswerDTO> answerDTOs) {
        QuizAttemptDTO dto = new QuizAttemptDTO();
        dto.setId(attempt.getId());
        dto.setQuizId(attempt.getQuiz().getId());
        dto.setStudentName(attempt.getStudentName());
        dto.setScore(attempt.getScore());
        dto.setTotalQuestions(attempt.getTotalQuestions());
        dto.setCompletedAt(attempt.getCompletedAt());

        if (answerDTOs != null) {
            dto.setAnswers(answerDTOs);
        }

        return dto;
    }
}