package com.taskmanagement.task_management.mapper;

import com.taskmanagement.task_management.dto.request.ProjectRequestDto;
import com.taskmanagement.task_management.dto.request.TeamsRequestDto;
import com.taskmanagement.task_management.dto.request.UserDto;
import com.taskmanagement.task_management.dto.response.ProjectResponseDto;
import com.taskmanagement.task_management.dto.response.UserResponseDto;
import com.taskmanagement.task_management.entity.Project;
import com.taskmanagement.task_management.entity.Team;
import com.taskmanagement.task_management.entity.User;
import com.taskmanagement.task_management.utills.ProjectStatus;
import com.taskmanagement.task_management.utills.Role;

public class RequestResponseMapper {

    private RequestResponseMapper() {}

    public static void dtoToEntity(User user, UserDto userDto) {
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        user.setRole(Role.valueOf(userDto.getRole().toUpperCase()));
    }

    public static UserResponseDto entityToDto(User user) {
        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setUserId(user.getId());
        userResponseDto.setUsername(user.getUsername());
        userResponseDto.setEmail(user.getEmail());
        userResponseDto.setRole(user.getRole().toString());

        return userResponseDto;
    }

    public static void dtoToEntity(ProjectRequestDto projectRequestDto, Project project) {
        project.setName(projectRequestDto.getProjectName());

        if(projectRequestDto.getDescription()!=null && !projectRequestDto.getDescription().isEmpty()) {
            project.setDescription(projectRequestDto.getDescription());
        }

        if(projectRequestDto.getStatus() != null && !projectRequestDto.getStatus().isEmpty()) {
            project.setStatus(ProjectStatus.valueOf(projectRequestDto.getStatus().toUpperCase()));
        }

        if(projectRequestDto.getStartDate() != null) {
            project.setStartDate(projectRequestDto.getStartDate());

        }

        if(projectRequestDto.getEndDate() != null) {
            project.setEndDate(projectRequestDto.getEndDate());
        }
    }

    public static void dtoToEntity(TeamsRequestDto teamsRequestDto, Team team) {

        team.setName(teamsRequestDto.getTeamName());

        if(teamsRequestDto.getDescription()!=null && !teamsRequestDto.getDescription().isEmpty()) {
            team.setDescription(teamsRequestDto.getDescription());
        }
    }

    public static ProjectResponseDto entityToDto(Project project) {
        ProjectResponseDto projectResponseDto = new ProjectResponseDto();

        projectResponseDto.setProjectId(project.getId());
        projectResponseDto.setProjectName(project.getName());
        projectResponseDto.setProjectDescription(project.getDescription());
        projectResponseDto.setProjectStatus(project.getStatus().toString());
        projectResponseDto.setProjectStartDate(project.getStartDate());
        projectResponseDto.setProjectEndDate(project.getEndDate());

        return projectResponseDto;
    }
}
