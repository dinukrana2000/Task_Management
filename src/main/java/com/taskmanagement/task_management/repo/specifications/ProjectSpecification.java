package com.taskmanagement.task_management.repo.specifications;

import com.taskmanagement.task_management.dto.request.ProjectSearchDto;
import com.taskmanagement.task_management.entity.Project;
import com.taskmanagement.task_management.entity.Project_;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public class ProjectSpecification {

    public static Specification<Project> generateSearchCriteria(ProjectSearchDto projectSearchDto) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if(Objects.nonNull(projectSearchDto.getProjectName()) && !projectSearchDto.getProjectName().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get(Project_.NAME), projectSearchDto.getProjectName()));
            }

            if(Objects.nonNull(projectSearchDto.getDescription()) && !projectSearchDto.getDescription().isEmpty()) {
                predicates.add(criteriaBuilder.like(root.get(Project_.DESCRIPTION),"%"
                        .concat(projectSearchDto.getDescription()).concat("%")));
            }

            if(Objects.nonNull(projectSearchDto.getProjectStatus()) && !projectSearchDto.getProjectStatus().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get(Project_.STATUS), projectSearchDto.getProjectStatus()));
            }


            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

    }

    public static Specification<Project> generateSearchCriteria() {
        return (root, query, criteriaBuilder) -> {
            AtomicReference<List<Predicate>> predicates = new AtomicReference<>(new ArrayList<>());


            return criteriaBuilder.and(predicates.get().toArray(new Predicate[0]));
        };

    }
}
