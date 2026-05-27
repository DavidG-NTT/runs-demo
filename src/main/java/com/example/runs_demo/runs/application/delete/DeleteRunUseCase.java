package com.example.runs_demo.runs.application.delete;

import com.example.runs_demo.runs.domain.repository.RunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeleteRunUseCase {

    private final RunRepository runRepository;

    @Transactional
    public void deleteById(UUID runId) {
        runRepository.deleteById(runId);
    }
}
