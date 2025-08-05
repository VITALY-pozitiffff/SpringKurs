package com.example.kursSpring_;

import static org.junit.jupiter.api.Assertions.*;

import com.example.kursSpring_.model.Question;
import com.example.kursSpring_.service.JavaQuestionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class JavaQuestionServiceTest {

    private JavaQuestionService service;
    private List<Question> questions;

    @BeforeEach
    public void setUp() {
        service = new JavaQuestionService();
        questions = new ArrayList<>();
        service.setQuestions(questions);
    }

    @Test
    public void testAddQuestion() {
        Question question = new Question("Кто основал компанию Apple?", "Стив Джобс");
        assertTrue(service.addQuestion(question));
        assertEquals(1, questions.size());
    }

    @Test
    public void testRemoveQuestion() {
        Question question = new Question("Кто основал компанию Apple?", "Стив Джобс");
        questions.add(question);
        assertTrue(service.removeQuestion(question));
        assertEquals(0, questions.size());
    }

    @Test
    public void testGetRandomQuestion() {
        Question question = new Question("Кто основал компанию Apple?", "Стив Джобс");
        questions.add(question);
        Question randomQuestion = service.getRandomQuestion();
        assertNotNull(randomQuestion);
        assertEquals(question, randomQuestion);
    }
}
