package com.aks.pollingApp.service;

import org.springframework.stereotype.Service;

import com.aks.pollingApp.Repo.PollRepo;
import com.aks.pollingApp.model.Poll;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PollService {

  private final PollRepo pollRepo;

  public Poll createPoll(Poll poll) {

    pollRepo.findByQuestion(poll.getQuestion())
        .ifPresent(existingPoll -> {
          throw new IllegalArgumentException("Poll with the same question already exists");
        });
    return pollRepo.save(poll);
  }

}
