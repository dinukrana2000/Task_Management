package com.taskmanagement.task_management.service.impl;

import com.taskmanagement.task_management.dto.ProjectRequestDto;
import com.taskmanagement.task_management.entity.Project;
import com.taskmanagement.task_management.entity.Team;
import com.taskmanagement.task_management.exception.CustomExceptions;
import com.taskmanagement.task_management.mapper.RequestResponseMapper;
import com.taskmanagement.task_management.mapper.ResponseGenerator;
import com.taskmanagement.task_management.repo.ProjectRepo;
import com.taskmanagement.task_management.repo.TeamRepo;
import com.taskmanagement.task_management.service.ProjectService;
import com.taskmanagement.task_management.utills.MessageConstant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepo projectRepo;

    private final ResponseGenerator responseGenerator;

    private final SecurityUserServiceImpl securityUserService;

    private final TeamRepo teamRepo;

    @Override
    @Transactional
    public ResponseEntity<Object> createProject(ProjectRequestDto projectRequestDto) {
        try{
            String username=securityUserService.getLoggedInUsername();

            if(securityUserService.checkUserExistFromUsername(username)){
                log.error("Admin or PM User does not exist {}",username);
                throw new CustomExceptions.UserDoesNotExist("user does not exist");
            }

            if(checkProjectNameExist(projectRequestDto.getProjectName())){
                log.error("Project name already exist");
                throw new CustomExceptions.ProjectAlreadyExistsException("project already exist");
            }

            //dto to entity mapper
            Project project = new Project();
            RequestResponseMapper.dtoToEntity(projectRequestDto,project);

            projectRepo.save(project);

            return responseGenerator.generateSuccessResponse(HttpStatus.CREATED,"107",
                    MessageConstant.PROJECT_CREATED);

        }catch (Exception e){
            log.error("error occurred when inserting {}",e.getMessage());
            throw e;
        }
    }

    private boolean checkProjectNameExist(String projectName){
        try {
            return projectRepo.existsByNameIgnoreCase(projectName);

        } catch (Exception e) {
            log.error(e.getMessage());
            throw e;
        }
    }

    @Override
    @Transactional
    public ResponseEntity<Object> assignTeams(ProjectRequestDto assignTeamRequest, String projectName){
        try{
            String username=securityUserService.getLoggedInUsername();

            if(securityUserService.checkUserExistFromUsername(username)){
                log.error("Admin or PM User does not exist");
                throw new CustomExceptions.UserDoesNotExist("user does not exist");
            }

            Project project = projectRepo.findByName(projectName)
                    .orElseThrow(() -> new CustomExceptions.ProjectNotFoundExistsException("Project not found"));

            //to remove duplicate ids
            List<BigInteger> uniqueIds=assignTeamRequest.getTeamIds().stream()
                    .distinct()
                    .toList();

            //validate teams exist from there ids and return
            List<Team> teams = validateTeamsIdExist(uniqueIds);

            teams.forEach(project.getTeams()::add);

            projectRepo.save(project);

            return responseGenerator.generateSuccessResponse(HttpStatus.OK,"109",
                    MessageConstant.TEAM_ASSIGNED);

        } catch (Exception e) {
            log.error("error occurred when Assigning {}",e.getMessage());
            throw e;
        }
    }

    private List<Team> validateTeamsIdExist(List<BigInteger> teamIds){

        List<Team> teams = teamRepo.findAllById(teamIds);

        if (teams.size() != teamIds.size()) {
            List<BigInteger> foundIds = teams.stream()
                    .map(Team::getId)
                    .toList();

            List<BigInteger> missing = teamIds.stream()
                    .filter(id -> !foundIds.contains(id))
                    .toList();

            log.error("Invalid team IDs: {}", missing);

            throw new CustomExceptions.InvalidRequestException("Invalid team IDs: " + missing);
        }

        return teams;

    }
}
