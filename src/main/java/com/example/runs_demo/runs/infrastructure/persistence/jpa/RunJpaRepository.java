package com.example.runs_demo.runs.infrastructure.persistence.jpa;

import com.example.runs_demo.runs.infrastructure.persistence.entity.RunEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RunJpaRepository extends JpaRepository<RunEntity, UUID> {

}
