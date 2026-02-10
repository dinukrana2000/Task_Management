package com.taskmanagement.task_management.dto.request;

import com.taskmanagement.task_management.annotation.ValueOfEnum;
import com.taskmanagement.task_management.validator.group.GetValidator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Sort;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommonRequestDto {

    private int pageNumber;

    private int pageSize;

    @ValueOfEnum(enumClass = Sort.Direction.class,message = "invalid sort direction"
            ,groups = {GetValidator.class})
    private String sortDirection;
}
