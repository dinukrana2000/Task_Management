package com.taskmanagement.task_management.repo.specifications;

import com.taskmanagement.task_management.dto.request.UserProfileSearchDto;
import com.taskmanagement.task_management.entity.User;
import com.taskmanagement.task_management.entity.User_;
import com.taskmanagement.task_management.utills.Role;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class UserProfileSpecification {

    public static Specification<User> generateSearchCriteria(UserProfileSearchDto userProfileSearchDto) {
        return (root, query, criteriaBuilder) -> {
          List<Predicate> predicates = new ArrayList<>();

          if(Objects.nonNull(userProfileSearchDto.getUsername()) && !userProfileSearchDto.getUsername().isEmpty()) {
              predicates.add(criteriaBuilder.equal(root.get(User_.username), userProfileSearchDto.getUsername()));
          }

          if(Objects.nonNull(userProfileSearchDto.getEmail()) && !userProfileSearchDto.getEmail().isEmpty()) {
              predicates.add(criteriaBuilder.like(root.get(User_.email),"%"
                      .concat(userProfileSearchDto.getEmail()).concat("%")));
          }

          predicates.add(criteriaBuilder.notEqual(root.get(User_.role), Role.ADMIN));

          return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

    }

    public static Specification<User> generateSearchCriteria() {
        return (root, query, criteriaBuilder) -> {
          List<Predicate> predicates = new ArrayList<>();

          predicates.add(criteriaBuilder.notEqual(root.get(User_.role), Role.ADMIN));

          return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

    }
}
