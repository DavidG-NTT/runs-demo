package com.example.runs_demo.runs.mapper;

import com.example.runs_demo.openapi.model.CreateRunRequest;
import com.example.runs_demo.openapi.model.RunResponse;
import com.example.runs_demo.runs.model.Run;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RunMapper {

    @Mapping(target = "runId", ignore = true)
    @Mapping(target = "gameName", source = "createRunRequest.gameName")
    @Mapping(target = "description", source = "createRunRequest.description")
    @Mapping(target = "difficulty", source = "createRunRequest.difficulty")
    @Mapping(target = "defeatedCannotReturnToTeam", source = "createRunRequest.defeatedCannotReturnToTeam")
    @Mapping(target = "startedDate", source = "createRunRequest.startedDate")
    @Mapping(target = "finishedDate", source = "createRunRequest.finishedDate")
    Run toEntity(CreateRunRequest createRunRequest);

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
