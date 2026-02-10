package com.taskmanagement.task_management.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDto {

    @NotBlank(message = "user name is mandatory")
    @NotEmpty(message = "user name is mandatory")
    @Size(min = 3, max = 50,message = "3-50 size")
    private String username;

    @NotBlank(message = "password is mandatory")
    @NotEmpty(message = "password is mandatory")
    @Size(min = 6,message = "6-? size")
    private String password;
}
