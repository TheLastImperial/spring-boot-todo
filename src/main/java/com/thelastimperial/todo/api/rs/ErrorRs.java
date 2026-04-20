package com.thelastimperial.todo.api.rs;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ErrorRs {
    private String message;
    private String error;
    private Integer status;
}
