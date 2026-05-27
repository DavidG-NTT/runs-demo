package com.example.runs_demo.runs.infrastructure;

import com.example.runs_demo.runs.domain.model.Run;
import com.example.runs_demo.runs.domain.repository.RunRepository;
import com.example.runs_demo.runs.infrastructure.persistence.entity.RunEntity;
import com.example.runs_demo.runs.infrastructure.persistence.jpa.RunJpaRepository;
import com.example.runs_demo.runs.infrastructure.persistence.mapper.RunEntityToRunMapper;
import com.example.runs_demo.runs.infrastructure.persistence.mapper.RunToRunEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class InMemoryRunRepository implements RunRepository {

    private final RunJpaRepository runJpaRepository;
    private final RunEntityToRunMapper runEntityToRunMapper;
    private final RunToRunEntityMapper runToRunEntityMapper;

    @Override
    public List<Run> findAll() {
        List<RunEntity> runEntities = runJpaRepository.findAll();
        return runEntityToRunMapper.toDomainList(runEntities);
    }

    @Override
    public Run findById(UUID runId) {
        RunEntity runEntity = runJpaRepository.findById(runId).orElse(null);
        if (runEntity != null) {
            return runEntityToRunMapper.toDomain(runEntity);
        } else {
            return null;
        }
    }

    @Override
    public Run save(Run run) {
        RunEntity runEntity = runToRunEntityMapper.toEntity(run);
        RunEntity runEntitySaved = runJpaRepository.save(runEntity);
        return runEntityToRunMapper.toDomain(runEntitySaved);
    }

    @Override
    public void deleteById(UUID runId) {
        runJpaRepository.deleteById(runId);
    }
}
