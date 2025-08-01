package com.mohit.question_service.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mohit.question_service.model.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {

    List<Question> findByCategory(String category);

    List<Question> findByQuestionTitle(String questionTitle);

    @Query(value = "SELECT q.id FROM question q WHERE q.category = :category ORDER BY RAND()", countQuery = "SELECT COUNT(*) FROM question q WHERE q.category = :category", nativeQuery = true)
    List<Integer> findRandomQuestionsByCategory(
            @Param("category") String category,
            Pageable pageable);
}