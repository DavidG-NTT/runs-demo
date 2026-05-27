package com.example.runs_demo.runs.application.get;

import com.example.runs_demo.runs.domain.model.Run;
import com.example.runs_demo.runs.domain.repository.RunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GetRunByIdUseCase {

    private final RunRepository runRepository;

    @Transactional(readOnly = true)
    public Run findById(UUID runId) {
        return runRepository.findById(runId);
    }
}
