package com.taskmanagement.task_management.controller;

import com.taskmanagement.task_management.dto.request.LoginRequestDto;
import com.taskmanagement.task_management.dto.request.UserDto;
import com.taskmanagement.task_management.dto.request.UserProfileRequestDto;
import com.taskmanagement.task_management.service.UserService;
import com.taskmanagement.task_management.validator.group.DeleteValidator;
import com.taskmanagement.task_management.validator.group.GetValidator;
import com.taskmanagement.task_management.validator.group.PatchValidator;
import com.taskmanagement.task_management.validator.group.UpdateValidator;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * This controller is for the user management activities with sign up and login
 * @author dinuk_ranasinghe
 */

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
@CrossOrigin
public class UserController {

    private final UserService userService;

    /**
     *  this API use for all user sign up
     * @param userRequest request Body
     * @return success message with response code
     */
    @PostMapping(value = "user/signup")
    @ResponseStatus(HttpStatus.CREATED)
    @CrossOrigin(origins = "*")
    public ResponseEntity<Object> signUp(@Valid @RequestBody UserDto userRequest)
    {
        return userService.signUp(userRequest);
    }

    /**
     * this Api uses for all user log in
     * @param loginRequestDto request body with username and password
     * @return success message,code and tokens as response body
     */
    @PostMapping(value = "user/login")
    @ResponseStatus(HttpStatus.OK)
    @CrossOrigin(origins = "*")
    public ResponseEntity<Object> login(@Valid @RequestBody LoginRequestDto loginRequestDto)
    {
        return userService.login(loginRequestDto.getUsername(), loginRequestDto.getPassword());
    }

    /**
     * this Api use all the users to view there profile
     * @return specific user related profile details
     */
    @GetMapping(value = "user/profile")
    @ResponseStatus(HttpStatus.OK)
    @CrossOrigin(origins = "*")
    public ResponseEntity<Object> getUserProfile()
    {
        return userService.getUserProfileDetails();
    }

    /**
     * this Api use by all users for update there profiles
     * @param userProfileRequestDto request body with updated parameters
     * @return success message with response code
     */
    @PatchMapping(value = "user/profile")
    @ResponseStatus(HttpStatus.CREATED)
    @CrossOrigin(origins = "*")
    public ResponseEntity<Object> updateUserProfile(@Validated({PatchValidator.class})
                                                    @RequestBody UserProfileRequestDto userProfileRequestDto)
    {
        return userService.updateUserProfileDetails(userProfileRequestDto);
    }

    /**
     * this Api user by admins to fetch all other users profile details by using pagination's, sorting and searching
     * protect by using spring method security
     * validate all the required fields by using spring validator groups
     * use jpa specification and spring criteria api for searching
     * use pageRequest for pagination and sorting
     * @param userProfileRequestDto request body with page number,size, sort colum,direction,search params.
     * @return return all the other user details according to the request
     */
    @PostMapping(value = "admin/profile")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('ADMIN')")
    @CrossOrigin(origins = "*")
    public ResponseEntity<Object> getUserProfilesList(
            @Validated({GetValidator.class})
            @RequestBody UserProfileRequestDto userProfileRequestDto
    )
    {
        return userService.getAllUsersProfileDetails(userProfileRequestDto);
    }

    /**
     * This Api uses by admins to update other user profiles except username and id
     * @param userProfileRequestDto request body pass the id, email, role
     * @return success message with code
     */
    @PutMapping(value = "admin/profile")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN')")
    @CrossOrigin(origins = "*")
    public ResponseEntity<Object> adminUpdateUserProfile(
            @Validated({UpdateValidator.class})
            @RequestBody UserProfileRequestDto userProfileRequestDto
    )
    {
        return userService.adminUpdateUserProfiles(userProfileRequestDto);
    }

    /**
     * This Api uses by admins to delete other user profiles
     * @param userProfileRequestDto request body pass the id
     * @return success message with code
     */

    @DeleteMapping(value = "admin/profile")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('ADMIN')")
    @CrossOrigin(origins = "*")
    public ResponseEntity<Object> adminDeleteUserProfile(
            @Validated({DeleteValidator.class})
            @RequestBody UserProfileRequestDto userProfileRequestDto
    )
    {
        return userService.adminDeleteUserProfiles(userProfileRequestDto);
    }

}
