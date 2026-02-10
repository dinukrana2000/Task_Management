package com.taskmanagement.task_management.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    @NotBlank(message = "user name is mandatory")
    @NotEmpty(message = "user name is mandatory")
    @Size(min = 3, max = 50,message = "3-50 size")
    private String username;

    @NotBlank(message = "email is mandatory")
    @NotEmpty(message = "email is mandatory")
    @Email(message = "should be valid email")
    @Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$", message = "should be correct pattern")
    private String email;

    @NotBlank(message = "password is mandatory")
    @NotEmpty(message = "password is mandatory")
    @Size(min = 6,message = "6-? size")
    private String password;

    @NotBlank(message = "re password is mandatory")
    @NotEmpty(message = "re password is mandatory")
    @Size(min = 6,message = "6-? size")
    private String confirmPassword;

    @Size(min = 2, max = 50,message = "3-50 size")
    private String role;


}
