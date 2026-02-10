package com.taskmanagement.task_management.repo;

import com.taskmanagement.task_management.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.Optional;

@Repository
public interface ProjectRepo extends JpaRepository<Project, BigInteger>, JpaSpecificationExecutor<Project> {
    boolean existsByNameIgnoreCase(String name);

    Optional<Project> findByName(String name);
}
