package com.example.runs_demo.runs.service;

import com.example.runs_demo.runs.model.Run;
import com.example.runs_demo.runs.repository.RunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GetRunByIdService {

    private final RunRepository runRepository;

    @Transactional(readOnly = true)
    public Optional<Run> findById(UUID runId) {
        return runRepository.findById(runId);
    }
}
