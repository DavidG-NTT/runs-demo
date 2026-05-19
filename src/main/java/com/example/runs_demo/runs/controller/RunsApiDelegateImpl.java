package com.example.runs_demo.runs.controller;

import com.example.runs_demo.runs.mapper.RunMapper;
import com.example.runs_demo.openapi.api.RunsApiDelegate;
import com.example.runs_demo.openapi.model.CreateRunRequest;
import com.example.runs_demo.openapi.model.RunResponse;
import com.example.runs_demo.runs.model.Run;
import com.example.runs_demo.runs.service.DeleteRunService;
import com.example.runs_demo.runs.service.GetRunByIdService;
import com.example.runs_demo.runs.service.ListRunsService;
import com.example.runs_demo.runs.service.UpsertRunService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RunsApiDelegateImpl implements RunsApiDelegate {

    private final RunMapper runMapper;
    private final ListRunsService listRunsService;
    private final GetRunByIdService getRunByIdService;
    private final UpsertRunService upsertRunService;
    private final DeleteRunService deleteRunService;

    @Override
    public ResponseEntity<List<RunResponse>> listRuns() {
        List<Run> runs = listRunsService.findAll();
        List<RunResponse> runResponseList = runMapper.toRunResponseList(runs);
        return ResponseEntity.ok(runResponseList);
    }

    @Override
    public ResponseEntity<RunResponse> getRunById(UUID runId) {
        Optional<Run> run = getRunByIdService.findById(runId);
        if (run.isPresent()) {
            RunResponse runResponse = runMapper.toResponse(run.get());
            return ResponseEntity.ok(runResponse);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Override
    public ResponseEntity<RunResponse> upsertRun(UUID runId, CreateRunRequest createRunRequest) {
        Optional<Run> existsRun = getRunByIdService.findById(runId);
        Run savedRun = upsertRunService.upsertRun(runId, createRunRequest);
        RunResponse runResponse = runMapper.toResponse(savedRun);

        if (existsRun.isPresent()) {
            return ResponseEntity.ok(runResponse);
        } else {
            return ResponseEntity.status(201).body(runResponse);
        }
    }

    @Override
    public ResponseEntity<Void> deleteRun(UUID runId) {
        Optional<Run> run = getRunByIdService.findById(runId);
        if (run.isPresent()) {
            deleteRunService.deleteById(runId);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
