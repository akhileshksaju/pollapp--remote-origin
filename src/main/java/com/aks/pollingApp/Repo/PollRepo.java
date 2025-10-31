package com.aks.pollingApp.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aks.pollingApp.model.Poll;

@Repository
public interface PollRepo extends JpaRepository<Poll, Long> {

  Optional<Poll> findByQuestion(String question);

}