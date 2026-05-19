package com.example.runs_demo.runs.service;

import com.example.runs_demo.openapi.model.CreateRunRequest;
import com.example.runs_demo.runs.mapper.RunMapper;
import com.example.runs_demo.runs.model.Run;
import com.example.runs_demo.runs.repository.RunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpsertRunService {

    private final RunRepository runRepository;
    private final RunMapper runMapper;

    @Transactional
    public Run upsertRun(UUID runId, CreateRunRequest createRunRequest) {
        Run run = runMapper.toEntity(createRunRequest);
        run.setRunId(runId);
        return runRepository.save(run);
    }
}
