package com.taskmanagement.task_management.controller;

import com.taskmanagement.task_management.dto.request.TeamsRequestDto;
import com.taskmanagement.task_management.service.TeamService;
import com.taskmanagement.task_management.validator.group.InsertValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * This Controller is uses for
 * Create and manage teams, Add/remove members from teams, Team-based project assignments.
 * @author dinuk_ranasinghe
 */

@RestController
@RequestMapping(value = "/v1")
@RequiredArgsConstructor
@CrossOrigin
public class TeamController {

    private final TeamService teamService;

    /**
     * This Api use for create teams only access for PM and ADMIN roles
     * @param teamsRequestDto request body validated from dto level
     * @return return success message after save in db level
     */

    @PostMapping(value = "team")
    @ResponseStatus(HttpStatus.CREATED)
    @CrossOrigin(origins = "*")
    @PreAuthorize("hasAnyRole('PM','ADMIN')")
    public ResponseEntity<Object> createNewTeam(@Validated({InsertValidator.class})
                                                @RequestBody TeamsRequestDto teamsRequestDto)
    {
        return teamService.createTeam(teamsRequestDto);
    }
}
