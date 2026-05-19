//package com.example.runs_demo.runs.mapper;
//
//import com.example.runs_demo.openapi.model.CreateRunRequest;
//import com.example.runs_demo.openapi.model.RunResponse;
//import com.example.runs_demo.runs.model.Run;
//
//import java.util.UUID;
//
//public class RunMapperManual {
//
//    public static RunResponse toResponse(Run run) {
//        if (run == null) {
//            return null;
//        }
//        RunResponse response = new RunResponse();
//        response.setRunId(run.getRunId());
//        response.setGameName(run.getGameName());
//        response.setDescription(run.getDescription());
//        response.setDifficulty(run.getDifficulty());
//        response.setDefeatedCannotReturnToTeam(run.getDefeatedCannotReturnToTeam());
//        response.setStartedDate(run.getStartedDate());
//        response.setFinishedDate(run.getFinishedDate());
//        return response;
//    }
//
//    public static Run toEntity(UUID runId, CreateRunRequest request) {
//        if (request == null) {
//            return null;
//        }
//        Run run = new Run();
//        run.setRunId(runId);
//        run.setGameName(request.getGameName());
//        run.setDescription(request.getDescription());
//        run.setDifficulty(request.getDifficulty());
//        run.setDefeatedCannotReturnToTeam(request.getDefeatedCannotReturnToTeam());
//        run.setStartedDate(request.getStartedDate());
//        run.setFinishedDate(request.getFinishedDate());
//        return run;
//    }
//
//}
