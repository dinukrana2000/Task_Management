package com.taskmanagement.task_management.service;

import com.taskmanagement.task_management.dto.TeamsRequestDto;
import org.springframework.http.ResponseEntity;

public interface TeamService {

    ResponseEntity<Object> createTeam(TeamsRequestDto teamsRequestDto);
}
