package com.thelastimperial.todo.services.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.thelastimperial.todo.api.rq.TodoCreateRq;
import com.thelastimperial.todo.domain.entities.TodoEntity;
import com.thelastimperial.todo.domain.repositories.TodoRepository;
import com.thelastimperial.todo.exceptions.UnprocesableContentException;
import com.thelastimperial.todo.services.TodoService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class TodoServiceImpl implements TodoService{
    private TodoRepository todoRepository;

    @Override
    public TodoEntity create(TodoCreateRq rq) {
        TodoEntity todoToSave = TodoEntity.builder().build();
        BeanUtils.copyProperties(rq, todoToSave);
        TodoEntity todoSaved = todoRepository.save(todoToSave);
        return todoSaved;
    }

    @Override
    public TodoEntity get(Long id) {
        TodoEntity todo = todoRepository
            .findById(id)
            .orElseThrow(UnprocesableContentException::new);
        return todo;
    }

    @Override
    public TodoEntity edit(Long id, TodoCreateRq rq) {
        TodoEntity todo = todoRepository
            .findById(id).orElseThrow(UnprocesableContentException::new);
        BeanUtils.copyProperties(rq, todo);
        return todoRepository.save(todo);
    }

    @Override
    public void delete(Long id) {
        todoRepository.deleteById(id);
    }

    @Override
    public Page<TodoEntity> getAll(String state, int page, int size) {
        Pageable pageable = PageRequest.of(page, size,
            Sort.by("updatedAt").descending()
        );

        if(state.isEmpty())
            return todoRepository.findAll(pageable);
        else
            return todoRepository.findByState(state, pageable);
    }
}
