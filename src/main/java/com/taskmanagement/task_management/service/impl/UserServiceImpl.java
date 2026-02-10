package com.taskmanagement.task_management.service.impl;

import com.taskmanagement.task_management.dto.request.UserDto;
import com.taskmanagement.task_management.dto.request.UserProfileRequestDto;
import com.taskmanagement.task_management.dto.response.UserResponseDto;
import com.taskmanagement.task_management.entity.User;
import com.taskmanagement.task_management.exception.CustomExceptions;
import com.taskmanagement.task_management.mapper.ResponseGenerator;
import com.taskmanagement.task_management.mapper.RequestResponseMapper;
import com.taskmanagement.task_management.repo.UserRepo;
import com.taskmanagement.task_management.repo.specifications.UserProfileSpecification;
import com.taskmanagement.task_management.security.JwtTokenUtil;
import com.taskmanagement.task_management.service.UserService;
import com.taskmanagement.task_management.utills.MessageConstant;
import com.taskmanagement.task_management.utills.Role;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
//since I am using this @RequiredArgsConstructor annotation does not need to initialize constructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    private final PasswordEncoder passwordEncoder;

    private final JwtTokenUtil jwtTokenUtil;

    private final ResponseGenerator responseGenerator;

    private final SecurityUserServiceImpl securityUserService;

    @Override
    @Transactional
    public ResponseEntity<Object> signUp(UserDto userRequest){
        try{

            if(checkUserExist(userRequest.getUsername(),userRequest.getEmail())){
                log.error("User already exists");
                throw new CustomExceptions.UserExistsException("User already exists");
                //no need to catch the run time exceptions it handled by global exception handler.
            }
             if(checkPasswordMismatch(userRequest.getPassword(),userRequest.getConfirmPassword())){
                log.error("Password mismatch");
                throw new CustomExceptions.PasswordMismatchException("Password mismatch");
            }

                String hashedPassword = passwordEncoder.encode(userRequest.getPassword());

                //DTO to entity mapping
                User user = new User();
                user.setPassword(hashedPassword);
                RequestResponseMapper.dtoToEntity(user,userRequest);

                userRepo.save(user);

                return responseGenerator.generateSuccessResponse(HttpStatus.CREATED,"98"
                        ,MessageConstant.SIGNUP_SUCCESS);


        }
        catch (Exception e){
            log.error("Unexpected error Occurred when sign in {}",e.getMessage());
            throw e;
        }

    }

    public boolean checkUserExist(String username,String email){
        try{
            List<User> userList=userRepo.findUsersByUsernameOrEmail(username,email);
            return !userList.isEmpty();

        }catch (Exception e){
            log.error(e.getMessage());
            throw e;
        }
    }

    public boolean checkPasswordMismatch(String password, String confirmPassword){
        try{

            return !password.equals(confirmPassword);

        }catch (Exception e){
            log.error(e.getMessage());
            throw e;
        }

    }

    @Override
    @Transactional
    public ResponseEntity<Object> login(String username, String password){
        try{

            if(securityUserService.checkUserExistFromUsername(username)){
                log.error("User does not exist");
                throw new CustomExceptions.UserDoesNotExist("user does not exist");
            }

            User user=userRepo.findByUsername(username);

            if(!passwordEncoder.matches(password,user.getPassword())){
                log.error("invalid password");
                throw new CustomExceptions.InvalidPasswordException("invalid password");
            }

            // Generate JWT tokens
            String accessToken = jwtTokenUtil.generateAccessToken(username,user.getRole().toString());
            String refreshToken = jwtTokenUtil.generateRefreshToken(username,user.getRole().toString());

            Map<String,Object> response=new HashMap<>();

            response.put("accessToken", accessToken);
            response.put("refreshToken", refreshToken);
            response.put("username", user.getUsername());
            response.put("role",user.getRole());

            log.info("User logged in : {}",user.getUsername());

            return responseGenerator.generateSuccessResponse(HttpStatus.OK,"99",MessageConstant.LOGIN_SUCCESS,
                    response,null);

        }
        catch (Exception e){
            log.error("Unexpected error Occurred when log in {}",e.getMessage());
            throw e;
        }

    }



    @Override
    public ResponseEntity<Object>  getUserProfileDetails(){
        try{
            String username= securityUserService.getLoggedInUsername();

            if(securityUserService.checkUserExistFromUsername(username)){
                log.error("Logged in User does not exist");
                throw new CustomExceptions.UserDoesNotExist("user does not exist");
            }

            User userProfileDetails=userRepo.findByUsername(username);

            UserResponseDto userResponseDto=RequestResponseMapper.entityToDto(userProfileDetails);

            log.info("User profile details : {}",userResponseDto);

            return responseGenerator.generateSuccessResponse(HttpStatus.OK,"100",MessageConstant.SUCCESSFULLY_GET,
                    userResponseDto,null);

        }
        catch (Exception e){
            log.error("error Occurred {}",e.getMessage());
            throw e;
        }

    }

    @Override
    @Transactional
    public ResponseEntity<Object> updateUserProfileDetails(UserProfileRequestDto userRequest){
        try{
            String username= securityUserService.getLoggedInUsername();

            if(securityUserService.checkUserExistFromUsername(username)){
                log.error("Logged in User does not exist");
                throw new CustomExceptions.UserDoesNotExist("user does not exist");
            }

            if(checkEmailExist(userRequest.getEmail())){
                log.error("Email already exist");
                throw new CustomExceptions.EmailExistsException("Email already exist please update dif email");
            }

            User user=userRepo.findByUsername(username);

            user.setEmail(userRequest.getEmail());

            userRepo.save(user);

            return responseGenerator.generateSuccessResponse(HttpStatus.CREATED,"101",
                    MessageConstant.PROFILE_UPDATED);

        }
        catch (Exception e){
            log.error("error Occurred update profile {}",e.getMessage());
            throw e;
        }
    }

    public boolean checkEmailExist(String email){
        try{

            return userRepo.existsByEmail(email);

        } catch (Exception e) {
            log.error(e.getMessage());
            throw e;
        }
    }

    @Override
    public ResponseEntity<Object> getAllUsersProfileDetails(UserProfileRequestDto userProfileRequestDto) {
        try{
            String username=securityUserService.getLoggedInUsername();

            if(securityUserService.checkUserExistFromUsername(username)){
                log.error("Admin User does not exist");
                throw new CustomExceptions.UserDoesNotExist("user does not exist");
            }

            PageRequest pageRequest;

            log.info("Getting all users profile details");

            if(Objects.nonNull(userProfileRequestDto.getSortColumn()) &&
                    !userProfileRequestDto.getSortColumn().isEmpty() &&
                    Objects.nonNull(userProfileRequestDto.getSortDirection()) &&
            !userProfileRequestDto.getSortDirection().isEmpty())
            {
               pageRequest =
                        PageRequest.of(userProfileRequestDto.getPageNumber(),userProfileRequestDto.getPageSize(),
                                Sort.by(Sort.Direction.valueOf(userProfileRequestDto.getSortDirection()),
                                        userProfileRequestDto.getSortColumn()));

            }
            else{
                pageRequest =
                        PageRequest.of(userProfileRequestDto.getPageNumber(),userProfileRequestDto.getPageSize());

            }

            log.info("complete the sort and order with page {}",pageRequest);

            List<User> userList=((Objects.isNull(userProfileRequestDto.getUserProfileSearchDto())) ?
                    userRepo.findAll(UserProfileSpecification.generateSearchCriteria(),pageRequest):
                    userRepo.findAll(UserProfileSpecification.generateSearchCriteria
                                    (userProfileRequestDto.getUserProfileSearchDto()),pageRequest)
                    ).getContent();

            log.info("complete the search criteria filtering");

            Long fullCount=((Objects.isNull(userProfileRequestDto.getUserProfileSearchDto())) ?
                    userRepo.count(UserProfileSpecification.generateSearchCriteria()):
                    userRepo.count(UserProfileSpecification.generateSearchCriteria
                            (userProfileRequestDto.getUserProfileSearchDto())));

            List<UserResponseDto> userResponseDtoList=userList.stream()
                    .map(RequestResponseMapper::entityToDto).toList();

            log.info("complete the list of users mapping to response dto");

            return responseGenerator.generateSuccessResponse(HttpStatus.OK,"102",
                    MessageConstant.SUCCESSFULLY_GET,userResponseDtoList,fullCount);

        }
        catch (Exception e){
            log.error(e.getMessage());
            throw e;
        }
    }

    @Override
    @Transactional
    public ResponseEntity<Object> adminUpdateUserProfiles(UserProfileRequestDto userProfileRequestDto){
        try{
            String username= securityUserService.getLoggedInUsername();

            if(securityUserService.checkUserExistFromUsername(username)){
                log.error("Admin User does not exist");
                throw new CustomExceptions.UserDoesNotExist("user does not exist");
            }

            Optional<User> user=userRepo.findByIdAndRoleNot(userProfileRequestDto.getUserId(),Role.ADMIN);

            if(user.isEmpty()){
                log.error("Can not find non Admin User profile id {}"
                        , userProfileRequestDto.getUserId());

                return responseGenerator.generateErrorResponse(
                                HttpStatus.NOT_FOUND,
                                "103",
                                MessageConstant.PROFILE_NOT_FOUND);
            }

            User userProfile=user.get();
            userProfile.setEmail(userProfileRequestDto.getEmail());
            userProfile.setRole(Role.valueOf(userProfileRequestDto.getRole().toUpperCase()));

            userRepo.save(userProfile);

            log.info("updated successfully");

            return responseGenerator.generateSuccessResponse(HttpStatus.CREATED,"104",
                    MessageConstant.PROFILE_UPDATED);

        }
        catch (Exception e){
            log.error("Error updating user profile", e);
            throw e;
        }
    }


    @Override
    @Transactional
    public ResponseEntity<Object> adminDeleteUserProfiles(UserProfileRequestDto userProfileRequestDto){
        try{
            String username=securityUserService.getLoggedInUsername();

            if(securityUserService.checkUserExistFromUsername(username)){
                log.error("Admin User does not exist");
                throw new CustomExceptions.UserDoesNotExist("user does not exist");
            }

            Optional<User> user=userRepo.findByIdAndRoleNot(userProfileRequestDto.getUserId(),Role.ADMIN);

            if(user.isEmpty()){
                log.error("Can not find non Admin User profile id {}"
                        , userProfileRequestDto.getUserId());

                return responseGenerator.generateErrorResponse(
                        HttpStatus.NOT_FOUND,
                        "105",
                        MessageConstant.PROFILE_NOT_FOUND);
            }

            User userProfile=user.get();

            userRepo.delete(userProfile);

            log.info("deleted successfully");

            return responseGenerator.generateSuccessResponse(HttpStatus.OK,"106",
                    MessageConstant.PROFILE_DELETED);


        } catch (Exception e) {
            log.error(e.getMessage());
            throw e;
        }
    }
}
