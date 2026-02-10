package com.taskmanagement.task_management.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.taskmanagement.task_management.annotation.ValueOfEnum;
import com.taskmanagement.task_management.utills.ProjectListSortType;
import com.taskmanagement.task_management.utills.ProjectStatus;
import com.taskmanagement.task_management.validator.group.AssignValidator;
import com.taskmanagement.task_management.validator.group.GetValidator;
import com.taskmanagement.task_management.validator.group.InsertValidator;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ProjectRequestDto extends CommonRequestDto {

    @NotBlank(message = "projectName is mandatory",groups = {InsertValidator.class})
    @Size(min = 3,max=100,message = "3-100 size")
    private String projectName;

    @Size(min = 3,message = "3-? size",groups = {InsertValidator.class})
    private String description;

    @ValueOfEnum(enumClass = ProjectStatus.class,message = "invalid project status type",
            groups = {InsertValidator.class})
    private String status;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    //multiple team id's for teams assign request
    @NotEmpty(message = "teamIds list cannot be empty", groups = {AssignValidator.class})
    private List<@NotNull(message = "teamId cannot be null") @Positive(message = "teamId must be a positive number")
            BigInteger> teamIds;


    @ValueOfEnum(enumClass = ProjectListSortType.class,
            message = "invalid column for sorting",groups = {GetValidator.class})
    private String sortColumn;

    @JsonProperty
    private ProjectSearchDto projectSearchDto;


}
