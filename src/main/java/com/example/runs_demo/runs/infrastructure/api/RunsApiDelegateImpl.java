package com.example.runs_demo.runs.infrastructure.api;

import com.example.runs_demo.openapi.api.RunsApiDelegate;
import com.example.runs_demo.openapi.model.CreateRunRequest;
import com.example.runs_demo.openapi.model.RunResponse;
import com.example.runs_demo.runs.application.delete.DeleteRunUseCase;
import com.example.runs_demo.runs.application.get.GetRunByIdUseCase;
import com.example.runs_demo.runs.application.list.ListRunsUseCase;
import com.example.runs_demo.runs.application.upsert.UpsertRunUseCase;
import com.example.runs_demo.runs.domain.model.Run;
import com.example.runs_demo.runs.infrastructure.api.mapper.RunRequestToRunMapper;
import com.example.runs_demo.runs.infrastructure.api.mapper.RunToRunResponseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RunsApiDelegateImpl implements RunsApiDelegate {

    private final ListRunsUseCase listRunsUseCase;
    private final GetRunByIdUseCase getRunByIdUseCase;
    private final UpsertRunUseCase upsertRunUseCase;
    private final DeleteRunUseCase deleteRunUseCase;
    private final RunRequestToRunMapper runRequestToRunMapper;
    private final RunToRunResponseMapper runToRunResponseMapper;

    @Override
    public ResponseEntity<List<RunResponse>> listRuns() {
        List<Run> runs = listRunsUseCase.findAll();
        List<RunResponse> runResponseList = runToRunResponseMapper.toRunResponseList(runs);
        return ResponseEntity.ok(runResponseList);
    }

    @Override
    public ResponseEntity<RunResponse> getRunById(UUID runId) {
        Run run = getRunByIdUseCase.findById(runId);
        if (run != null) {
            RunResponse runResponse = runToRunResponseMapper.toResponse(run);
            return ResponseEntity.ok(runResponse);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Override
    public ResponseEntity<RunResponse> upsertRun(UUID runId, CreateRunRequest createRunRequest) {
        Run existsRun = getRunByIdUseCase.findById(runId);
        Run run = runRequestToRunMapper.toDomain(createRunRequest);
        Run savedRun = upsertRunUseCase.upsertRun(runId, run);
        RunResponse runResponse = runToRunResponseMapper.toResponse(savedRun);

        if (existsRun != null) {
            return ResponseEntity.ok(runResponse);
        } else {
            return ResponseEntity.status(201).body(runResponse);
        }
    }

    @Override
    public ResponseEntity<Void> deleteRun(UUID runId) {
        Run run = getRunByIdUseCase.findById(runId);
        if (run != null) {
            deleteRunUseCase.deleteById(runId);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
