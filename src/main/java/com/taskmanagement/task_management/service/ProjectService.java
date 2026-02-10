package com.taskmanagement.task_management.service;

import com.taskmanagement.task_management.dto.request.ProjectRequestDto;
import org.springframework.http.ResponseEntity;

public interface ProjectService {

    ResponseEntity<Object> createProject(ProjectRequestDto projectRequestDto);

    ResponseEntity<Object> assignTeams(ProjectRequestDto teamAssignRequest, String projectName);

    ResponseEntity<Object> getAllProjectList(ProjectRequestDto projectRequestDto);
}
