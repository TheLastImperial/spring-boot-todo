package com.thelastimperial.todo.api.rs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class TodoRs {
    private Long id;
    private String name;
    private String description;
    private String state;
}
