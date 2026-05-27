package com.example.runs_demo.runs.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Run {

    private UUID runId;

    private String gameName;

    private String description;

    private Difficulty difficulty;

    private Boolean defeatedCannotReturnToTeam;

    private LocalDate startedDate;

    private LocalDate finishedDate;
}
