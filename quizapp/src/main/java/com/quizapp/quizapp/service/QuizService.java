// package com.quizapp.quizapp.service;

// import java.util.List;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.stereotype.Service;

// import com.quizapp.quizapp.model.Question;
// import com.quizapp.quizapp.model.Quiz;
// import com.quizapp.quizapp.repository.QuestionRepository;
// import com.quizapp.quizapp.repository.QuizRepository;

// @Service
// public class QuizService {

//     @Autowired
//     private QuizRepository quizRepository;

//     @Autowired
//     private QuestionRepository questionRepository;

//     public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
//         List<Question> questions = questionRepository.findRandomQuestionsByCategory(category, numQ);

//         Quiz quiz = new Quiz();
//         quiz.setTitle(title);
//         quiz.setQuestions(questions);

//         quizRepository.save(quiz);

//         return ResponseEntity.status(201)
//                 .body("Quiz created successfully with ID: " + quiz.getId());
//     }
// }

package com.quizapp.quizapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.quizapp.quizapp.model.Question;
import com.quizapp.quizapp.model.QuestionWrapper;
import com.quizapp.quizapp.model.Quiz;
import com.quizapp.quizapp.model.Response;
import com.quizapp.quizapp.repository.QuestionRepository;
import com.quizapp.quizapp.repository.QuizRepository;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuestionRepository questionRepository;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Question> questions = questionRepository.findRandomQuestionsByCategory(
                category,
                PageRequest.of(0, numQ));

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);

        quizRepository.save(quiz);

        return ResponseEntity.status(201)
                .body("Quiz created successfully with ID: " + quiz.getId());
    }

    @Transactional
    public List<QuestionWrapper> getQuizQuestions(Integer id) {
        // Fetch the quiz from the database
        Optional<Quiz> quiz = quizRepository.findById(id);
        // Check if the quiz is present
        if (quiz.isPresent()) {
            // Get the questions from the quiz object
            List<Question> questionsFromDB = quiz.get().getQuestions();
            List<QuestionWrapper> questionsForUser = new ArrayList<>();
            // Loop through each question and convert it to QuestionWrapper
            for (Question q : questionsFromDB) {
                QuestionWrapper qw = new QuestionWrapper(
                        q.getId(),
                        q.getQuestionTitle(),
                        q.getOption1(),
                        q.getOption2(),
                        q.getOption3(),
                        q.getOption4());
                questionsForUser.add(qw); // Add each mapped question to the list
            }
            return questionsForUser;
        } else {
            // Handle case when the quiz is not found
            throw new RuntimeException("Quiz not found with ID: " + id);
        }
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));

        List<Question> questions = quiz.getQuestions();
        int right = 0;

        for (int i = 0; i < responses.size() && i < questions.size(); i++) {
            if (responses.get(i).getResponse() != null &&
                    responses.get(i).getResponse().equals(questions.get(i).getRightAnswer())) {
                right++;
            }
        }

        return new ResponseEntity<>(right, HttpStatus.OK);
    }

}
