package com.example.runs_demo.runs.application.list;

import com.example.runs_demo.runs.domain.model.Run;
import com.example.runs_demo.runs.domain.repository.RunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListRunsUseCase {

    private final RunRepository runRepository;

    @Transactional(readOnly = true)
    public List<Run> findAll() {
        return runRepository.findAll();
    }
}
