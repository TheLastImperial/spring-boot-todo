package com.thelastimperial.todo.api.advices;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.thelastimperial.todo.api.rs.ErrorRs;
import com.thelastimperial.todo.exceptions.UnprocesableContentException;

@RestControllerAdvice
@ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
public class UnprocessableController {

    @ExceptionHandler(UnprocesableContentException.class)
    public ErrorRs unprocessableContent(UnprocesableContentException e){
        return ErrorRs.builder()
            .status(HttpStatus.UNPROCESSABLE_CONTENT.value())
            .error(HttpStatus.UNPROCESSABLE_CONTENT.name())
            .message(HttpStatus.UNPROCESSABLE_CONTENT.name())
            .build();
    }
}
