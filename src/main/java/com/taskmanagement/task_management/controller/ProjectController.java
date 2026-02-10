package com.taskmanagement.task_management.controller;

import com.taskmanagement.task_management.dto.request.ProjectRequestDto;
import com.taskmanagement.task_management.service.ProjectService;
import com.taskmanagement.task_management.validator.group.AssignValidator;
import com.taskmanagement.task_management.validator.group.GetValidator;
import com.taskmanagement.task_management.validator.group.InsertValidator;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * This Controller is use for Project related API management
 * Create, read, update, delete projects, Assign teams to projects,
 * Project status tracking (**Planning, In Progress, Completed, On Hold**)
 * @author dinuk_ranasinghe
 */

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
@CrossOrigin
public class ProjectController {

    private final ProjectService projectService;

    /**
     * this API use for project creation only accessible for ADMIN and PM roles
     * @param projectRequestDto request body
     * @return success response message after creating project in db
     */
    @PostMapping(value = "project")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN', 'PM')")
    @CrossOrigin(origins = "*")
    public ResponseEntity<Object> createNewProject(
            @Validated({InsertValidator.class})
            @RequestBody ProjectRequestDto projectRequestDto)
    {
        return projectService.createProject(projectRequestDto);
    }

    /**
     * This Api is created to assign one-many teams in to project and only accessible for ADMIN and PM roles
     * @param teamAssignRequestDto request Body with AssignValidator validation
     * @param projectName path variable
     * @return success of failure response after insert raw's in to mapping table.
     */

    @PostMapping(value = "project/{projectName}/teams")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasAnyRole('ADMIN', 'PM')")
    @CrossOrigin(origins = "*")
    public ResponseEntity<Object> assignTeamsToProject(
            @Validated({AssignValidator.class})
            @RequestBody ProjectRequestDto teamAssignRequestDto,@PathVariable @NotBlank String projectName)
    {
        return projectService.assignTeams(teamAssignRequestDto,projectName);
    }

    /**
     * This Api is used to list down all the projects with their details but only access for PM and Admin roles
     * Pagination, sorting ,searching include required  fields in request Body
     * @param projectRequestDto request Body with GetValidator validation
     * @return fetch all the details according to the request
     */
    @PostMapping(value = "project/getAll")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasAnyRole('ADMIN', 'PM')")
    @CrossOrigin(origins = "*")
    public ResponseEntity<Object> getAllProjects(
            @Validated({GetValidator.class})
            @RequestBody ProjectRequestDto projectRequestDto
    )
    {
        return projectService.getAllProjectList(projectRequestDto);
    }

}
