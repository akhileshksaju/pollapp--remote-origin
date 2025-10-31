package com.aks.pollingApp.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aks.pollingApp.model.Poll;
import com.aks.pollingApp.service.PollService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/polls")
@RequiredArgsConstructor
public class PollController {

  private final PollService pollService;

  @PostMapping()
  public Poll createPoll(@RequestBody Poll poll) {
    // TODO: process POST request
    poll = pollService.createPoll(poll);

    return poll;
  }

}
