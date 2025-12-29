package com.taskmanagement.task_management.service.impl;

import com.taskmanagement.task_management.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class SecurityUserServiceImpl {

    private final UserRepo userRepo;

    /**
     * Get currently logged-in username
     */
    public String getLoggedInUsername() {
        try {
            return SecurityContextHolder
                    .getContext()
                    .getAuthentication()
                    .getName();
        } catch (Exception e) {
            log.error("Error getting logged-in username", e);
            throw e;
        }
    }

    /**
     * Check whether user exists by username
     * returns true if user DOES NOT exist
     */
    public boolean checkUserExistFromUsername(String username){
        try{

            return !userRepo.existsByUsername(username);

        } catch (Exception e) {
            log.error(e.getMessage());
            throw e;
        }
    }
}
