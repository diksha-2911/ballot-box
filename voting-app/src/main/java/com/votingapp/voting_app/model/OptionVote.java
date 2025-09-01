package com.votingapp.voting_app.model;


import jakarta.persistence.Embeddable;
import org.springframework.stereotype.Component;

@Component
@Embeddable
public class OptionVote {

    private String voteOption;
    private int voteCount;

    public OptionVote() {
    }

    public OptionVote(String voteOption, int voteCount) {
        this.voteOption = voteOption;
        this.voteCount = voteCount;
    }

    public String getVoteOption() {
        return voteOption;
    }

    public void setVoteOption(String voteOption) {
        this.voteOption = voteOption;
    }

    public int getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(int voteCount) {
        this.voteCount = voteCount;
    }
}
