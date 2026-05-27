package com.example.runs_demo.runs.domain.repository;

import com.example.runs_demo.runs.domain.model.Run;

import java.util.List;
import java.util.UUID;

public interface RunRepository {
    List<Run> findAll();
    Run findById(UUID runId);
    Run save(Run run);
    void deleteById(UUID runId);
}
