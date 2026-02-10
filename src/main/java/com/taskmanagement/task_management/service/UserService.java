package com.taskmanagement.task_management.service;

import com.taskmanagement.task_management.dto.request.UserDto;
import com.taskmanagement.task_management.dto.request.UserProfileRequestDto;
import org.springframework.http.ResponseEntity;

public interface UserService {

    ResponseEntity<Object> signUp(UserDto userRequest);

    ResponseEntity<Object> login(String username, String password);

    ResponseEntity<Object> getUserProfileDetails();

    ResponseEntity<Object> updateUserProfileDetails(UserProfileRequestDto userRequest);

    ResponseEntity<Object> getAllUsersProfileDetails(UserProfileRequestDto userProfileRequestDto);

    ResponseEntity<Object> adminUpdateUserProfiles(UserProfileRequestDto userProfileRequestDto);

    ResponseEntity<Object> adminDeleteUserProfiles(UserProfileRequestDto userProfileRequestDto);

}
