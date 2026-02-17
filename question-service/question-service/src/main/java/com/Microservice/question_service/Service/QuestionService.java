package com.Microservice.question_service.Service;


import com.Microservice.question_service.DTO.Response;
import com.Microservice.question_service.Model.Question;
import com.Microservice.question_service.Model.QuizWrapper;
import com.Microservice.question_service.Repository.QuestionRepo;
import org.hibernate.query.spi.Limit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepo repo;
    public ResponseEntity<List<Question>> getAllQuestions() {
       try{
           return new ResponseEntity<>(repo.findAll(),HttpStatus.OK);
       }
       catch (Exception e)
       {
           e.printStackTrace();
       }
        return new  ResponseEntity<>(repo.findAll(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question ques) {
        repo.save(ques);
        return new ResponseEntity<>("success",HttpStatus.CREATED);
    }


    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, Integer numQ)
    {
        List<Integer> listquestion= repo.getQuestionsByCategoryLimit(category, numQ);
        return new ResponseEntity<>(listquestion,HttpStatus.OK);
    }

    public ResponseEntity<List<QuizWrapper>> getQuestionsFromID(List<Integer> quesid)
    {
        List<QuizWrapper> qwrap=new ArrayList<>();
        List<Question> ques=new ArrayList<>();
        for(int id:quesid)
        {
            ques.add(repo.findById(id).get());

        }
        for(Question q:ques)
        {
            QuizWrapper tqw=new QuizWrapper(q.getQuestion(),q.getId(),q.getOptionA(),
                    q.getOptionB(),q.getOptionC(),q.getOptionD());
            qwrap.add(tqw);
        }
        return new ResponseEntity<>(qwrap,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {

        int ans=0;

        for(Response res:responses)
        {
            Question q=repo.findById(res.getId()).get();
            if(res.getResponse().equals(q.getCorrectAnswer()))
             ans++;
        }
        return new ResponseEntity<>(ans,HttpStatus.OK);
    }
}
