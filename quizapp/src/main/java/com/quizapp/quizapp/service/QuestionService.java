package com.quizapp.quizapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.quizapp.quizapp.dto.QuestionDTO;
import com.quizapp.quizapp.model.Question;
import com.quizapp.quizapp.repository.QuestionRepository;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionRepository.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
    }

    public ResponseEntity<String> addQuestion(QuestionDTO questiondDto) {
        try {
            Question question = new Question();
            question.setQuestionTitle(questiondDto.getQuestionTitle());
            question.setOption1(questiondDto.getOption1());
            question.setOption2(questiondDto.getOption2());
            question.setOption3(questiondDto.getOption3());
            question.setOption4(questiondDto.getOption4());
            question.setRightAnswer(questiondDto.getRightAnswer());
            question.setDifficultlevel(questiondDto.getDifficultlevel());
            question.setCategory(questiondDto.getCategory());

            return new ResponseEntity<>(questionRepository.save(question).getQuestionTitle(), HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error adding question");
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(questionRepository.findByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
    }

    public ResponseEntity<String> deleteQuestionsByCategory(String category) {
        try {
            List<Question> questions = questionRepository.findByCategory(category);
            if (questions.isEmpty()) {
                return new ResponseEntity<>("No questions found in this category", HttpStatus.NOT_FOUND);
            }
            questionRepository.deleteAll(questions);
            return new ResponseEntity<>("Questions deleted successfully", HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting questions");
    }

}
