package com.taskmanagement.task_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectResponseDto {

    private BigInteger projectId;

    private String projectName;

    private String projectDescription;

    private String projectStatus;

    private LocalDate projectStartDate;

    private LocalDate projectEndDate;
}
