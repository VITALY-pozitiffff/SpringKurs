package com.example.kursSpring_.service;

import com.example.kursSpring_.model.Question;

import java.util.ArrayList;
import java.util.List;

// Реализация интерфейса
public class ExaminerServiceImpl implements ExaminerService {
    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public List<Question> getQuestions(int amount) throws IllegalArgumentException {
        List<Question> allQuestions = questionService.findAll();
        if (allQuestions.size() < amount) {
            throw new IllegalArgumentException("Недостаточно вопросов");
        }

        List<Question> result = new ArrayList<>(amount);
        while (result.size() < amount) {
            Question q = questionService.getRandomQuestion();
            if (!result.contains(q)) {
                result.add(q);
            }
        }
        return result;
    }
}