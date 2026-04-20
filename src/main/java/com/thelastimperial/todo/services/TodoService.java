package com.thelastimperial.todo.services;

import org.springframework.data.domain.Page;

import com.thelastimperial.todo.api.rq.TodoCreateRq;
import com.thelastimperial.todo.domain.entities.TodoEntity;

public interface TodoService {
    public TodoEntity create(TodoCreateRq rq);
    public TodoEntity get(Long id);
    public TodoEntity edit(Long id, TodoCreateRq rq);
    public void delete(Long id);
    public Page<TodoEntity> getAll(String state, int page, int size);
}
