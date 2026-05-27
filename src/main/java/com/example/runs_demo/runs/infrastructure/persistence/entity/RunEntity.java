package com.example.runs_demo.runs.infrastructure.persistence.entity;

import com.example.runs_demo.runs.domain.model.Difficulty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "runs")
public class RunEntity {

    @Id
    @Column(name = "run_id")
    private UUID runId;

    @Column(name = "game_name")
    private String gameName;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty")
    private Difficulty difficulty;

    @Column(name = "defeated_cannot_return_to_team")
    private Boolean defeatedCannotReturnToTeam;

    @Column(name = "started_date")
    private LocalDate startedDate;

    @Column(name = "finished_date")
    private LocalDate finishedDate;
}
