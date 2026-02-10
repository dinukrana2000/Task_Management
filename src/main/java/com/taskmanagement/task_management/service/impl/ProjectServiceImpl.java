package com.taskmanagement.task_management.service.impl;

import com.taskmanagement.task_management.dto.request.ProjectRequestDto;
import com.taskmanagement.task_management.dto.response.ProjectResponseDto;
import com.taskmanagement.task_management.entity.Project;
import com.taskmanagement.task_management.entity.Team;
import com.taskmanagement.task_management.exception.CustomExceptions;
import com.taskmanagement.task_management.mapper.RequestResponseMapper;
import com.taskmanagement.task_management.mapper.ResponseGenerator;
import com.taskmanagement.task_management.repo.ProjectRepo;
import com.taskmanagement.task_management.repo.TeamRepo;
import com.taskmanagement.task_management.repo.specifications.ProjectSpecification;
import com.taskmanagement.task_management.service.ProjectService;
import com.taskmanagement.task_management.utills.MessageConstant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.util.List;
import java.util.Objects;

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

    @Override
    public ResponseEntity<Object> getAllProjectList (ProjectRequestDto projectRequestDto){
        try{
            String username=securityUserService.getLoggedInUsername();

            if(securityUserService.checkUserExistFromUsername(username)){
                log.error("Admin User does not exist");
                throw new CustomExceptions.UserDoesNotExist("user does not exist");
            }

            PageRequest pageRequest;

            log.info("Getting all users profile details");

            if(Objects.nonNull(projectRequestDto.getSortColumn()) &&
                    !projectRequestDto.getSortColumn().isEmpty() &&
                    Objects.nonNull(projectRequestDto.getSortDirection()) &&
                    !projectRequestDto.getSortDirection().isEmpty())
            {
                pageRequest =
                        PageRequest.of(projectRequestDto.getPageNumber(),projectRequestDto.getPageSize(),
                                Sort.by(Sort.Direction.valueOf(projectRequestDto.getSortDirection()),
                                        projectRequestDto.getSortColumn()));

            }
            else{
                pageRequest =
                        PageRequest.of(projectRequestDto.getPageNumber(),projectRequestDto.getPageSize());

            }

            log.info("complete the sort and order with page {}",pageRequest);

            List<Project> projectList=((Objects.isNull(projectRequestDto.getProjectSearchDto())) ?
                    projectRepo.findAll(ProjectSpecification.generateSearchCriteria(),pageRequest):
                    projectRepo.findAll(ProjectSpecification.generateSearchCriteria
                            (projectRequestDto.getProjectSearchDto()),pageRequest)
            ).getContent();

            log.info("complete the search criteria filtering");

            Long fullCount=((Objects.isNull(projectRequestDto.getProjectSearchDto())) ?
                    projectRepo.count(ProjectSpecification.generateSearchCriteria()):
                    projectRepo.count(ProjectSpecification.generateSearchCriteria
                            (projectRequestDto.getProjectSearchDto())));

            List<ProjectResponseDto> projectResponseDtoList=projectList.stream()
                    .map(RequestResponseMapper::entityToDto).toList();

            log.info("complete the list of projects mapping to response dto");

            return responseGenerator.generateSuccessResponse(HttpStatus.OK,"110",
                    MessageConstant.SUCCESSFULLY_GET,projectResponseDtoList,fullCount);

        } catch (Exception e) {
            log.error("error occurred fetching project details {}",e.getMessage());
            throw e;
        }
    }

}
