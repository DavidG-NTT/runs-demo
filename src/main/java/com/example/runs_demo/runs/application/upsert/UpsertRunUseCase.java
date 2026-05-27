package com.example.runs_demo.runs.application.upsert;

import com.example.runs_demo.runs.domain.model.Run;
import com.example.runs_demo.runs.domain.repository.RunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpsertRunUseCase {

    private final RunRepository runRepository;

    @Transactional
    public Run upsertRun(UUID runId, Run run) {
        run.setRunId(runId);
        return runRepository.save(run);
    }
}
