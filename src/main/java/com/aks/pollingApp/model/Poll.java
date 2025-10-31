package com.aks.pollingApp.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor

public class Poll {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String question;

  @ElementCollection(fetch = FetchType.LAZY)
  @CollectionTable(name = "poll_options", joinColumns = @JoinColumn(name = "id"))
  private List<String> options = new ArrayList<>();

  @ElementCollection
  private List<String> votes = new ArrayList<>();

}
