package com.taskmanagement.task_management.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectSearchDto {
    private String projectName;

    private String description;

    private String projectStatus;
}
