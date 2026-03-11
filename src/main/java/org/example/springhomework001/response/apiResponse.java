package org.example.springhomework001.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record apiResponse<T> (
        Boolean success,
        String message,
        HttpStatus status,
        T payload,
        LocalDateTime timestamp
) {

}
