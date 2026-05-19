package com.example.runs_demo.runs.repository;

import com.example.runs_demo.runs.model.Run;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RunRepository extends JpaRepository<Run, UUID> {

}
