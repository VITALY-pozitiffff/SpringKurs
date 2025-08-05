package com.example.kursSpring_.controller;

import com.example.kursSpring_.service.JavaQuestionService;
import com.example.kursSpring_.model.Question;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {
    private final JavaQuestionService service;

    public JavaQuestionController(JavaQuestionService service) {
        this.service = service;
    }

    @GetMapping()
    public List<Question> getAllQuestions() {
        return service.findAll();
    }

    @PostMapping("/add")
    public boolean addQuestion(@RequestParam("question") String question,
                               @RequestParam("answer") String answer) {
        return service.addQuestion(new Question(question, answer));
    }

    @DeleteMapping("/remove")
    public boolean deleteQuestion(@RequestParam("question") String question,
                                  @RequestParam("answer") String answer) {
        return service.removeQuestion(new Question(question, answer));
    }
}

