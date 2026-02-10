package com.taskmanagement.task_management.dto.request;

import com.taskmanagement.task_management.validator.group.InsertValidator;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class TeamsRequestDto extends CommonRequestDto {

    @NotBlank(message = "team name is mandatory",groups = {InsertValidator.class})
    @NotEmpty(message = "team name is mandatory",groups = {InsertValidator.class})
    @Size(min = 3,max=100,message = "3-100 size")
    private String teamName;

    @Size(max = 255, message = "255 size max",groups = {InsertValidator.class})
    private String description;
}
