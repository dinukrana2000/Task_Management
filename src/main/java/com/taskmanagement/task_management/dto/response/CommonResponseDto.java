package com.taskmanagement.task_management.dto.response;

import lombok.Data;

@Data
public class CommonResponseDto {

    private String responseCode;
    private String responseMessage;
    private Long fullCount;
    private Object data;
}
