package com.quizapp.quizapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.quizapp.quizapp.model.Question;
import com.quizapp.quizapp.model.QuestionWrapper;
import com.quizapp.quizapp.model.Response;
import com.quizapp.quizapp.service.QuizService;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(
            @RequestParam String category,
            @RequestParam int numQ,
            @RequestParam String title) {
        return quizService.createQuiz(category, numQ, title);

    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getQuizQuestions(@PathVariable Integer id) {
        try {
            List<QuestionWrapper> questionsForUser = quizService.getQuizQuestions(id);
            return new ResponseEntity<>(questionsForUser, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(
            @PathVariable Integer id,
            @RequestBody List<Response> responses) {
        return quizService.calculateResult(id, responses);
    }

}

