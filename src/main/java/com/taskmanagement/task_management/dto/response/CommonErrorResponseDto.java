package com.taskmanagement.task_management.dto.response;

import lombok.Data;

@Data
public class CommonErrorResponseDto {

    private String errorResponseCode;
    private String errorResponseMessage;
    private Object data;
}
