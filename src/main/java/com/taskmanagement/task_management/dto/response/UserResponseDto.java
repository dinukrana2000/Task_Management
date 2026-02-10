package com.taskmanagement.task_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {

    private BigInteger userId;
    private String username;
    private String email;
    private String role;

}
