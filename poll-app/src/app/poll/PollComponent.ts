import { Component, OnInit } from '@angular/core';
import { PollService } from '../PollService';
import { Poll } from '../poll.models';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-poll',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './poll.html',
  styleUrl: './poll.css'
})
export class PollComponent implements OnInit{
  newPoll: Poll = {
    id: 0,
    question: '',
    votes: [
      { voteOption: '', voteCount: 0},
      { voteOption: '', voteCount: 0}
    ]
  };

  polls: Poll[] = [];

  constructor(private pollService: PollService) {
  }

  ngOnInit(): void {
      this.loadPolls();
  }

  loadPolls() {
    this.pollService.getPolls().subscribe({
      next: (data) => {
        this.polls = data;
      },
      error: (error) => {
        console.error("Error fetching polls: ", error);
      }
    });
  }

  addOption() {
    this.newPoll.votes.push({ voteOption: '', voteCount: 0});
  }

  createPoll() {
    this.pollService.createPoll(this.newPoll).subscribe({
      next: (createdPoll) => {
        this.polls.push(createdPoll);
        this.resetPoll();
      },
      error: (error) => {
        console.error("Error creating polls: ", error);
      }
    });
  }

  resetPoll() {
    this.newPoll = {
      id: 0,
      question: '',
      votes: [
        { voteOption: '', voteCount: 0},
        { voteOption: '', voteCount: 0}
      ]
    };
  }

  vote(pollId: number, optionIndex: number) {
    this.pollService.vote(pollId, optionIndex).subscribe({
      next: () => {
        const poll = this.polls.find(p => p.id === pollId);
        if (poll) {
          poll.votes[optionIndex].voteCount++;
        }
      },
      error: (error) => {
        console.error("Error voting on a poll: ", error);
      }
    });
  }

  trackByIndex(index: number): number {
    return index;
  }
}