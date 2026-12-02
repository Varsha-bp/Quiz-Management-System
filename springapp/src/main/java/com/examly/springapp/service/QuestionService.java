package com.examly.springapp.service;

import com.examly.springapp.dto.OptionDTO;
import com.examly.springapp.dto.QuestionDTO;
import com.examly.springapp.exception.ValidationException;
import com.examly.springapp.model.Option;
import com.examly.springapp.model.Question;
import com.examly.springapp.model.Quiz;
import com.examly.springapp.repository.OptionRepository;
import com.examly.springapp.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class QuestionService {

@Autowired
private QuestionRepository questionRepository;

@Autowired
private OptionRepository optionRepository;

@Autowired
private QuizService quizService;

public QuestionDTO addQuestionToQuiz(Long quizId, QuestionDTO questionDTO) {

validateQuestion(questionDTO);

Quiz quiz = quizService.findById(quizId);

Question question = Question.builder()
.quiz(quiz)
.questionText(questionDTO.getQuestionText())
.questionType(questionDTO.getQuestionType())
.options(new ArrayList<>())
.build();

Question savedQuestion = questionRepository.save(question);


List<Option> options = new ArrayList<>();
for (OptionDTO optionDTO : questionDTO.getOptions()) {
Option option = Option.builder()
.question(savedQuestion)
.optionText(optionDTO.getOptionText())
.isCorrect(optionDTO.getIsCorrect())
.build();
options.add(option);
}


List<Option> savedOptions = optionRepository.saveAll(options);
savedQuestion.setOptions(savedOptions);

return convertToDTO(savedQuestion);
}

private void validateQuestion(QuestionDTO questionDTO) {
long correctAnswers = questionDTO.getOptions().stream()
.mapToLong(option -> option.getIsCorrect() ? 1 : 0)
.sum();

if (correctAnswers != 1) {
throw new ValidationException("Each question must have exactly one correct option");
}
}

private QuestionDTO convertToDTO(Question question) {
QuestionDTO questionDTO = new QuestionDTO();
questionDTO.setId(question.getId());
questionDTO.setQuestionText(question.getQuestionText());
questionDTO.setQuestionType(question.getQuestionType());
questionDTO.setQuizId(question.getQuiz().getId());

if (question.getOptions() != null && !question.getOptions().isEmpty()) {
List<OptionDTO> optionDTOs = question.getOptions().stream()
.map(this::convertOptionToDTO)
.collect(Collectors.toList());
questionDTO.setOptions(optionDTOs);
}

return questionDTO;
}

private OptionDTO convertOptionToDTO(Option option) {
OptionDTO optionDTO = new OptionDTO();
optionDTO.setId(option.getId());
optionDTO.setOptionText(option.getOptionText());
optionDTO.setIsCorrect(option.getIsCorrect());
optionDTO.setQuestionId(option.getQuestion().getId());
return optionDTO;
}
}