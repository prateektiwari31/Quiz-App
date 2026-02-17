package com.Microservice.quiz_service.Service;

import com.Microservice.quiz_service.DTO.Response;
import com.Microservice.quiz_service.Feign.QuizFeign;
import com.Microservice.quiz_service.Model.Quiz;
import com.Microservice.quiz_service.Model.QuizWrapper;
import com.Microservice.quiz_service.Repository.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {

    @Autowired
    private QuizRepo repo;

    @Autowired
    private QuizFeign quizFeign;

    public ResponseEntity<String> createQuiz(String category, Integer numQ, String title)
    {
        List<Integer> questions=quizFeign.getQuestionsForQuiz(category,numQ).getBody();
        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionsids(questions);
        repo.save(quiz);

        return new ResponseEntity<>("success", HttpStatus.OK);
    }

    public ResponseEntity<List<QuizWrapper>> getQuizQuestions(Integer id) {
        Quiz quiz= repo.findById(id).get();
        List<Integer> questions=quiz.getQuestionsids();
        ResponseEntity<List<QuizWrapper>> quesids=quizFeign.getQiestionsFromID(questions);
        return new ResponseEntity<>(quesids.getBody(),HttpStatus.OK);
    }

    public ResponseEntity<Integer> submitResult(int id, List<Response> responses) {

        return new ResponseEntity<>(quizFeign.getScore(responses).getBody(),HttpStatus.OK);
    }
}
