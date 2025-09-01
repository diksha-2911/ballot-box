package com.votingapp.voting_app.service;

import com.votingapp.voting_app.model.OptionVote;
import com.votingapp.voting_app.model.Poll;
import com.votingapp.voting_app.repo.PollRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PollService {

    @Autowired
    private PollRepo repo;

    public Poll save(Poll poll) {
        return repo.save(poll);
    }

    public List<Poll> getAllPolls() {
        return repo.findAll();
    }

    public Optional<Poll> getPollById(Long id) {
        return repo.findById(id);
    }

    public void addVote(Long pollId, int optionIndex) {
        Poll poll = repo.findById(pollId)
                        .orElseThrow(() -> new RuntimeException("Poll Not Found"));

        List<OptionVote> options = poll.getVotes();

        if(optionIndex<0 || optionIndex>options.size()){
            throw new IllegalArgumentException("Invalid option");
        }

        OptionVote selectedOption = options.get(optionIndex);

        selectedOption.setVoteCount(selectedOption.getVoteCount()+1);

        repo.save(poll);
    }
}
