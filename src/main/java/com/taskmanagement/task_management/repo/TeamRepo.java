package com.taskmanagement.task_management.repo;

import com.taskmanagement.task_management.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;

@Repository
public interface TeamRepo extends JpaRepository<Team, BigInteger> {

    boolean existsByNameIgnoreCase(String name);
}
