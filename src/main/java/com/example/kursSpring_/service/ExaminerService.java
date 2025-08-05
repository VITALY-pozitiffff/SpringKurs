package com.example.kursSpring_.service;

import com.example.kursSpring_.model.Question;

import java.util.List;

public interface ExaminerService {
    List<Question> getQuestions(int amount);
}
