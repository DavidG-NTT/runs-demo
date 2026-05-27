package com.example.runs_demo.runs.infrastructure.api.mapper;

import com.example.runs_demo.openapi.model.RunResponse;
import com.example.runs_demo.runs.domain.model.Run;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RunToRunResponseMapper {

    @Mapping(target = "runId", source = "run.runId")
    @Mapping(target = "gameName", source = "run.gameName")
    @Mapping(target = "description", source = "run.description")
    @Mapping(target = "difficulty", source = "run.difficulty")
    @Mapping(target = "defeatedCannotReturnToTeam", source = "run.defeatedCannotReturnToTeam")
    @Mapping(target = "startedDate", source = "run.startedDate")
    @Mapping(target = "finishedDate", source = "run.finishedDate")
    RunResponse toResponse(Run run);

    @Mapping(target = "runId", source = "run.runId")
    @Mapping(target = "gameName", source = "run.gameName")
    @Mapping(target = "description", source = "run.description")
    @Mapping(target = "difficulty", source = "run.difficulty")
    @Mapping(target = "defeatedCannotReturnToTeam", source = "run.defeatedCannotReturnToTeam")
    @Mapping(target = "startedDate", source = "run.startedDate")
    @Mapping(target = "finishedDate", source = "run.finishedDate")
    List<RunResponse> toRunResponseList(List<Run> runs);
}
