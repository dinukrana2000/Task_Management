package com.taskmanagement.task_management.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.taskmanagement.task_management.annotation.ValueOfEnum;
import com.taskmanagement.task_management.utills.Role;
import com.taskmanagement.task_management.utills.UserProfileListSortType;
import com.taskmanagement.task_management.validator.group.DeleteValidator;
import com.taskmanagement.task_management.validator.group.GetValidator;
import com.taskmanagement.task_management.validator.group.PatchValidator;
import com.taskmanagement.task_management.validator.group.UpdateValidator;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserProfileRequestDto extends CommonRequestDto {

    @NotNull(message = "can not be null userID", groups = {UpdateValidator.class, DeleteValidator.class})
    @Min(value = 1 , message = "can not less that 1 for userID", groups = {UpdateValidator.class,DeleteValidator.class})
    private BigInteger userId;

    @NotBlank(message = "email is mandatory",groups = {PatchValidator.class,UpdateValidator.class})
    @NotEmpty(message = "email is mandatory",groups = {PatchValidator.class,UpdateValidator.class})
    @Email(message = "should be valid email",groups = {PatchValidator.class,UpdateValidator.class})
    @Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$",
            message = "should be correct pattern",groups = {PatchValidator.class,UpdateValidator.class})
    private String email;

    @ValueOfEnum(enumClass = Role.class,message = "invalid role type",
            groups = {UpdateValidator.class})
    private String role;

    @ValueOfEnum(enumClass = UserProfileListSortType.class,
            message = "invalid colum for sorting",groups = {GetValidator.class})
    private String sortColumn;

    @JsonProperty
    private UserProfileSearchDto userProfileSearchDto;
}
