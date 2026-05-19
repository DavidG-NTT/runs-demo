package com.example.runs_demo.runs.service;

import com.example.runs_demo.runs.repository.RunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeleteRunService {

    private final RunRepository runRepository;

    @Transactional
    public void deleteById(UUID runId) {
        runRepository.deleteById(runId);
    }
}
