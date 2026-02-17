package com.Microservice.question_service.Controller;

import com.Microservice.question_service.DTO.Response;
import com.Microservice.question_service.Model.Question;
import com.Microservice.question_service.Model.QuizWrapper;
import com.Microservice.question_service.Service.QuestionService;
import jakarta.persistence.PostRemove;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    private QuestionService service;
    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions()
    {
      return service.getAllQuestions();
    }

    @PostMapping("addQuestion")
    public ResponseEntity<String> addQuestion(@RequestBody Question ques)
    {
        return service.addQuestion(ques);

    }

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz
            (@RequestParam String category,@RequestParam Integer numQ)
    {
        return service.getQuestionsForQuiz(category,numQ);
    }

    @PostMapping("get")
    public ResponseEntity<List<QuizWrapper>> getQiestionsFromID(@RequestBody List<Integer> quesid)
    {
      return service.getQuestionsFromID(quesid);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses)
    {
        return service.getScore(responses);
    }


}
