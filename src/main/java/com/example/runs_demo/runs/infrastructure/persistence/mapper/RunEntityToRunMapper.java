package com.example.runs_demo.runs.infrastructure.persistence.mapper;

import com.example.runs_demo.runs.domain.model.Run;
import com.example.runs_demo.runs.infrastructure.persistence.entity.RunEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RunEntityToRunMapper {

    @Mapping(target = "runId", source = "runEntity.runId")
    @Mapping(target = "gameName", source = "runEntity.gameName")
    @Mapping(target = "description", source = "runEntity.description")
    @Mapping(target = "difficulty", source = "runEntity.difficulty")
    @Mapping(target = "defeatedCannotReturnToTeam", source = "runEntity.defeatedCannotReturnToTeam")
    @Mapping(target = "startedDate", source = "runEntity.startedDate")
    @Mapping(target = "finishedDate", source = "runEntity.finishedDate")
    Run toDomain(RunEntity runEntity);

    List<Run> toDomainList(List<RunEntity> runEntities);
}
