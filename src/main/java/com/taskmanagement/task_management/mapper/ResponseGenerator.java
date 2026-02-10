package com.taskmanagement.task_management.mapper;

import com.taskmanagement.task_management.dto.response.CommonErrorResponseDto;
import com.taskmanagement.task_management.dto.response.CommonResponseDto;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class ResponseGenerator {

    private final MessageSource messageSource;

    public ResponseGenerator(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public ResponseEntity<Object> generateSuccessResponse(HttpStatus httpStatus,
                                                          String responseCode,String responseMessage,
                                                          Object dataObject,Long fullCount) {

        CommonResponseDto commonResponseDto=new CommonResponseDto();

        commonResponseDto.setResponseCode(responseCode);
        commonResponseDto.setResponseMessage(messageSource.getMessage(responseMessage,null,null));
        commonResponseDto.setFullCount(fullCount);
        commonResponseDto.setData(dataObject);

        return ResponseEntity.status(httpStatus).body(commonResponseDto);
    }

    public ResponseEntity<Object> generateSuccessResponse(HttpStatus httpStatus,
                                                          String responseCode,String responseMessage) {

        CommonResponseDto commonResponseDto=new CommonResponseDto();

        commonResponseDto.setResponseCode(responseCode);
        commonResponseDto.setResponseMessage(messageSource.getMessage(responseMessage,null,null));

        return ResponseEntity.status(httpStatus).body(commonResponseDto);
    }

    public ResponseEntity<Object> generateErrorResponse(HttpStatus httpStatus,
                                                          String errorResponseCode,String errorResponseMessage) {

        CommonErrorResponseDto commonErrorResponseDto=new CommonErrorResponseDto();

        commonErrorResponseDto.setErrorResponseCode(errorResponseCode);
        commonErrorResponseDto.setErrorResponseMessage(messageSource.getMessage(errorResponseMessage,null,null));

        return ResponseEntity.status(httpStatus).body(commonErrorResponseDto);
    }
}
