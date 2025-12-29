package com.taskmanagement.task_management.repo;

import com.taskmanagement.task_management.entity.User;
import com.taskmanagement.task_management.utills.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, BigInteger>, JpaSpecificationExecutor<User> {

    List<User> findUsersByUsernameOrEmail(String username,String email);

    User findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    Optional<User> findByIdAndRoleNot(BigInteger userId, Role role);
}
