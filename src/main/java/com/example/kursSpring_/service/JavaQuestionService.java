package com.example.kursSpring_.service;

import com.example.kursSpring_.model.Question;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class JavaQuestionService implements QuestionService {
    private final List<Question> questions = new ArrayList<>();

    @Override
    public List<Question> findAll() {
        return questions;
    }

    @Override
    public boolean addQuestion(Question question) {
        if (!questions.contains(question)) {
            questions.add(question);
            return true;
        }
        return false;
    }

    @Override
    public boolean removeQuestion(Question question) {
        return questions.remove(question);
    }

    public Question getRandomQuestion() {
        Random random = new Random();
        int index = random.nextInt(questions.size());
        return questions.get(index);
    }

    public void setQuestions(List<Question> questions) {
        this.questions.clear();
        this.questions.addAll(questions);
    }
}