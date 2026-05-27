package com.example.runs_demo.runs.infrastructure.api.mapper;

import com.example.runs_demo.openapi.model.CreateRunRequest;
import com.example.runs_demo.runs.domain.model.Run;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RunRequestToRunMapper {

    @Mapping(target = "runId", ignore = true)
    @Mapping(target = "gameName", source = "createRunRequest.gameName")
    @Mapping(target = "description", source = "createRunRequest.description")
    @Mapping(target = "difficulty", source = "createRunRequest.difficulty")
    @Mapping(target = "defeatedCannotReturnToTeam", source = "createRunRequest.defeatedCannotReturnToTeam")
    @Mapping(target = "startedDate", source = "createRunRequest.startedDate")
    @Mapping(target = "finishedDate", source = "createRunRequest.finishedDate")
    Run toDomain(CreateRunRequest createRunRequest);
}
