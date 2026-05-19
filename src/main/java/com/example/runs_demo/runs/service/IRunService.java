package com.example.runs_demo.runs.service;

import com.example.runs_demo.openapi.model.CreateRunRequest;
import com.example.runs_demo.runs.model.Run;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IRunService {
    List<Run> findAll();
    Optional<Run> findById(UUID runId);
    Run upsertRun(UUID runId, CreateRunRequest createRunRequest);
    void deleteById(UUID runId);
}
