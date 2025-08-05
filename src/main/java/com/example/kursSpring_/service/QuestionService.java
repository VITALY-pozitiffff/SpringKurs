package com.example.kursSpring_.service;

import com.example.kursSpring_.model.Question;

import java.util.List;

public interface QuestionService {
    List<Question> findAll();
    boolean addQuestion(Question question);
    boolean removeQuestion(Question question);
    Question getRandomQuestion();
}
