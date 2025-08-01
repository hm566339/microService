package com.mohit.question_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

import com.mohit.question_service.dto.QuestionDTO;
import com.mohit.question_service.model.Question;
import com.mohit.question_service.model.QuestionWrapper;
import com.mohit.question_service.model.Response;
import com.mohit.question_service.repository.QuestionRepository;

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

    // genterate random questions for quiz
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, Integer numQuestions) {
        List<Integer> questions = questionRepository.findRandomQuestionsByCategory(
                categoryName,
                PageRequest.of(0, numQuestions));
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsByCategory(List<Integer> questionIds) {
        List<QuestionWrapper> wrappers = new ArrayList<>();

        List<Question> questions = new ArrayList<>();

        for (Integer id : questionIds) {
            questions.add(questionRepository.findById(id).orElse(null));
        }

        for (Question question : questions) {
            if (question != null) {
                QuestionWrapper wrapper = new QuestionWrapper();
                wrapper.setId(question.getId());
                wrapper.setQuestionTitle(question.getQuestionTitle());
                wrapper.setOption1(question.getOption1());
                wrapper.setOption2(question.getOption2());
                wrapper.setOption3(question.getOption3());
                wrapper.setOption4(question.getOption4());
                wrappers.add(wrapper);
            }
        }

        return new ResponseEntity<>(wrappers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {

        int right = 0;

        for (Response response : responses) {
            Question question = questionRepository.findById(response.getId()).get();
            if (question.getRightAnswer().equals(question.getRightAnswer())) {
                right++;
            }
        }

        return new ResponseEntity<>(right, HttpStatus.OK);
    }

}
