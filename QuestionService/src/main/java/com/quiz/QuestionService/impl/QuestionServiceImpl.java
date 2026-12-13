package com.quiz.QuestionService.impl;

import com.quiz.QuestionService.entities.Question;
import com.quiz.QuestionService.repositories.QuestionRepository;
import com.quiz.QuestionService.services.QuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {

    private QuestionRepository quetionRepository;

    public QuestionServiceImpl(QuestionRepository quetionRepository) {
        this.quetionRepository = quetionRepository;
    }

    @Override
    public Question create(Question question) {
        return quetionRepository.save(question);
    }

    @Override
    public List<Question> get() {
        return quetionRepository.findAll();
    }

    @Override
    public Question getOne(Long id) {
        return quetionRepository.findById(id).orElseThrow(() -> new RuntimeException("Question not found"));
    }

    @Override
    public List<Question> getQuestionsOfQuiz(Long quizId) {
        return quetionRepository.findByQuizId(quizId);
    }
}
