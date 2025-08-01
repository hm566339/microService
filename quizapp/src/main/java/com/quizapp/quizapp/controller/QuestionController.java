package com.quizapp.quizapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quizapp.quizapp.dto.QuestionDTO;
import com.quizapp.quizapp.model.Question;
import com.quizapp.quizapp.service.QuestionService;

@RestController
@RequestMapping("questions")
public class QuestionController {

    @Autowired
    private QuestionService qusetionService;

    @GetMapping("allQuestions")
    public List<Question> getQuestion() {
        return qusetionService.getAllQuestions().getBody();
    }

    @PostMapping("addQuestion")
    public String addQuestion(@RequestBody QuestionDTO questionDto) {
        return qusetionService.addQuestion(questionDto).getBody();
    }

    @GetMapping("/{category}")
    public List<Question> getQuestionsByCategory(@PathVariable String category) {
        return qusetionService.getQuestionsByCategory(category).getBody();
    }

    @DeleteMapping("/delete/{category}")
    public String deleteQuestionsByCategory(@PathVariable String category) {
        return qusetionService.deleteQuestionsByCategory(category).getBody();
    }

}
