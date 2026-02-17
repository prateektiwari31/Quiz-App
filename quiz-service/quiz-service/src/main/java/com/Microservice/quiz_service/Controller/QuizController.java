package com.Microservice.quiz_service.Controller;

import com.Microservice.quiz_service.DTO.QuizDTO;
import com.Microservice.quiz_service.DTO.Response;
import com.Microservice.quiz_service.Model.QuizWrapper;
import com.Microservice.quiz_service.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    private QuizService qser;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDTO quizDTO)
    {
        return qser.createQuiz(quizDTO.getCategory(),quizDTO.getNumQ(),quizDTO.getTitle());
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuizWrapper>> getQuizQuestions(@PathVariable int id)
    {
        return qser.getQuizQuestions(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitResult(@PathVariable int id, @RequestBody List<Response> responses)
    {
        return qser.submitResult(id, responses);
    }


}
