package com.example.runs_demo.runs.service;

import com.example.runs_demo.openapi.model.CreateRunRequest;
import com.example.runs_demo.runs.mapper.RunMapper;
import com.example.runs_demo.runs.model.Run;
import com.example.runs_demo.runs.repository.RunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RunService implements IRunService {

    private final RunRepository runRepository;
    private final RunMapper runMapper;

    @Override
    @Transactional(readOnly = true)
    public List<Run> findAll() {
        return runRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Run> findById(UUID runId) {
        return runRepository.findById(runId);
    }

    @Override
    @Transactional
    public Run upsertRun(UUID runId, CreateRunRequest createRunRequest) {
        Run run = runMapper.toEntity(createRunRequest);
        run.setRunId(runId);
        return runRepository.save(run);
    }

    @Override
    @Transactional
    public void deleteById(UUID runId) {
        runRepository.deleteById(runId);
    }

}
