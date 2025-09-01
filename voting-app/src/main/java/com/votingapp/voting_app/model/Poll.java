package com.votingapp.voting_app.model;


import jakarta.persistence.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


@Component
@Entity
public class Poll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String question;

    @ElementCollection
    private List<OptionVote> votes = new ArrayList<>();

    public Poll() {
    }

    public Poll(int id, String question, List<String> options, List<OptionVote> votes) {
        this.id = id;
        this.question = question;
        this.votes = votes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<OptionVote> getVotes() {
        return votes;
    }

    public void setVotes(List<OptionVote> votes) {
        this.votes = votes;
    }
}
