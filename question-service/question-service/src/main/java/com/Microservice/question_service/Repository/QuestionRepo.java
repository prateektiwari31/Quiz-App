package com.Microservice.question_service.Repository;


import com.Microservice.question_service.Model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {

    @Query(value = "Select q.id from Question q where q.category=:category ORDER BY RANDOM() LIMIT :numQ",
            nativeQuery = true)
    List<Integer> getQuestionsByCategoryLimit(String category, int numQ);
}
