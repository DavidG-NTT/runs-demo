package com.example.runs_demo.runs.service;

import com.example.runs_demo.runs.model.Run;
import com.example.runs_demo.runs.repository.RunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListRunsService {

    private final RunRepository runRepository;

    @Transactional(readOnly = true)
    public List<Run> findAll() {
        return runRepository.findAll();
    }
}
