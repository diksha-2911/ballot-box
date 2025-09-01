package com.votingapp.voting_app.controller;

import com.votingapp.voting_app.request.Vote;

import com.votingapp.voting_app.model.Poll;
import com.votingapp.voting_app.service.PollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/polls")
@CrossOrigin("http://localhost:4200/")
public class PollController {

    @Autowired
    private PollService service;

    @PostMapping
    public Poll addPoll(@RequestBody Poll poll){
        return service.save(poll);
    }

    @GetMapping
    public List<Poll> getAllPolls(){
        return service.getAllPolls();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Poll> getPollById(@PathVariable Long id){
        return service.getPollById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); //returning only Poll will give null if not found. this will give 404
    }

    @PostMapping("/vote")
    public void Vote(@RequestBody Vote vote){
        System.out.println(vote.getOptionIndex());
        service.addVote(vote.getPollId(), vote.getOptionIndex());
    }
}
