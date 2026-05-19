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
    Run toEntity(CreateRunRequest createRunRequest);
    RunResponse toResponse(Run run);

    List<RunResponse> toRunResponseList(List<Run> runs);
}
