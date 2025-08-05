package com.example.kursSpring_;

import static org.junit.jupiter.api.Assertions.*;

import com.example.kursSpring_.model.Question;
import com.example.kursSpring_.service.ExaminerServiceImpl;
import com.example.kursSpring_.service.JavaQuestionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class ExaminerServiceImplTest {

    private ExaminerServiceImpl examinerService;
    private JavaQuestionService questionService;

    @BeforeEach
    public void setUp() {
        questionService = new JavaQuestionService();
        examinerService = new ExaminerServiceImpl(questionService);
    }

    @Test
    public void testGetQuestions() {
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("Кто основал компанию Apple?", "Стив Джобс"));
        questions.add(new Question("В каком году вышел первый айфон", "в 2007 вышел первый айфон"));

        questionService.setQuestions(questions); // Используем метод setQuestions

        List<Question> result = examinerService.getQuestions(2);
        assertEquals(2, result.size());
        assertEquals(questions, result);
    }

    @Test
    public void testGetQuestionsNotEnough() {
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("Кто основал компанию Apple?", "Стив Джобс"));

        questionService.setQuestions(questions); // Используем метод setQuestions

        assertThrows(IllegalArgumentException.class, () -> examinerService.getQuestions(3));
    }
}