package com.Microservice.quiz_service.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "quiz")
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;



    @ElementCollection

    private List<Integer> questionsids;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Integer> getQuestionsids() {
        return questionsids;
    }

    public void setQuestionsids(List<Integer> questionsids) {
        this.questionsids = questionsids;
    }
}
