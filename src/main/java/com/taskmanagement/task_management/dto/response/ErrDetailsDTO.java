package com.taskmanagement.task_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrDetailsDTO {
    private Date timestamp;
    private String message;
    private String details;
}
