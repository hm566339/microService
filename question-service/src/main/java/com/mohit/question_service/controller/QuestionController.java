package com.mohit.question_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mohit.question_service.dto.QuestionDTO;
import com.mohit.question_service.model.Question;
import com.mohit.question_service.model.QuestionWrapper;
import com.mohit.question_service.model.Response;
import com.mohit.question_service.service.QuestionService;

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

    @GetMapping("genrate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName,
            @RequestParam Integer numQuestions) {
        return qusetionService.getQuestionsForQuiz(categoryName, numQuestions);
    }

    @PostMapping("getQuestionBy")
    public ResponseEntity<List<QuestionWrapper>> getQuestionBy(@RequestBody List<Integer> questionIds) {

        return qusetionService.getQuestionsByCategory(questionIds);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses) {
        return qusetionService.getScore(responses);

    }

}
