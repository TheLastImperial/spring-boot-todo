package com.thelastimperial.todo.api.rq;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class TodoCreateRq implements Serializable {
    private String name;
    private String description;
    private String state;
}
