package com.example.runs_demo.runs.infrastructure.persistence.mapper;

import com.example.runs_demo.runs.domain.model.Run;
import com.example.runs_demo.runs.infrastructure.persistence.entity.RunEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RunToRunEntityMapper {

    @Mapping(target = "runId", source = "run.runId")
    @Mapping(target = "gameName", source = "run.gameName")
    @Mapping(target = "description", source = "run.description")
    @Mapping(target = "difficulty", source = "run.difficulty")
    @Mapping(target = "defeatedCannotReturnToTeam", source = "run.defeatedCannotReturnToTeam")
    @Mapping(target = "startedDate", source = "run.startedDate")
    @Mapping(target = "finishedDate", source = "run.finishedDate")
    RunEntity toEntity(Run run);
}
