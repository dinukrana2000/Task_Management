package com.taskmanagement.task_management.service.impl;

import com.taskmanagement.task_management.dto.request.TeamsRequestDto;
import com.taskmanagement.task_management.entity.Team;
import com.taskmanagement.task_management.exception.CustomExceptions;
import com.taskmanagement.task_management.mapper.RequestResponseMapper;
import com.taskmanagement.task_management.mapper.ResponseGenerator;
import com.taskmanagement.task_management.repo.TeamRepo;
import com.taskmanagement.task_management.service.TeamService;
import com.taskmanagement.task_management.utills.MessageConstant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TeamServiceImpl implements TeamService {

    private final TeamRepo teamRepo;

    private final ResponseGenerator responseGenerator;

    private final SecurityUserServiceImpl securityUserService;

    @Override
    @Transactional
    public ResponseEntity<Object> createTeam(TeamsRequestDto teamsRequestDto) {
        try{
            String loggedInUsername=securityUserService.getLoggedInUsername();

            if(securityUserService.checkUserExistFromUsername(loggedInUsername)){
                log.error("Admin or PM User does not exist");
                throw new CustomExceptions.UserDoesNotExist("user does not exist");
            }

            if(checkTeamExist(teamsRequestDto.getTeamName())){
                log.error("Team name already exist");
                throw new CustomExceptions.TeamAlreadyExistsException("team name already exist");
            }

            //dto to entity mapper
            Team team=new Team();
            RequestResponseMapper.dtoToEntity(teamsRequestDto,team);

            teamRepo.save(team);

            return responseGenerator.generateSuccessResponse(HttpStatus.CREATED,"108",
                    MessageConstant.TEAM_CREATED);

        } catch (Exception e) {
            log.error("error occurred when inserting {}",e.getMessage());
            throw  e;
        }

    }

    private boolean checkTeamExist(String teamName){
        try{
            return teamRepo.existsByNameIgnoreCase(teamName);

        }catch (Exception e){
            log.error("error occurred when checking team {}",e.getMessage());
            throw e;
        }
    }

}
