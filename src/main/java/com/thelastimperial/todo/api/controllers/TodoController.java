package com.thelastimperial.todo.api.controllers;

import java.net.URI;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.thelastimperial.todo.api.rq.TodoCreateRq;
import com.thelastimperial.todo.api.rs.TodoRs;
import com.thelastimperial.todo.domain.entities.TodoEntity;
import com.thelastimperial.todo.services.TodoService;

import lombok.AllArgsConstructor;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@AllArgsConstructor
@RestController
@RequestMapping("/todos")
public class TodoController {
    private TodoService todoService;

    @PostMapping
    public ResponseEntity<TodoRs> create(
        @RequestBody TodoCreateRq rq, UriComponentsBuilder ucb
    ){

        TodoEntity todoCreated = todoService.create(rq);
        URI location = ucb
            .path( "/todos/{}")
            .buildAndExpand(todoCreated.getId())
            .toUri();

        return ResponseEntity
            .created(location)
            .body(entityToRs(todoCreated));
    }
    @GetMapping("/{id}")
    public ResponseEntity<TodoRs> get(@PathVariable Long id) {
        return ResponseEntity.ok(entityToRs(todoService.get(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoRs> edit(
        @RequestBody TodoCreateRq rq, @PathVariable Long id
    ){
        return ResponseEntity.ok(entityToRs(todoService.edit(id, rq)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        todoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public Page<TodoRs> getAll(
        @RequestParam(defaultValue = "") String state,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size
    ) {
        if(page > 0 )
            page -= 1;

        Page<TodoEntity> pageTodoEntity = todoService.getAll(state, page, size);
        Page<TodoRs> pageRs = pageTodoEntity.map(entity -> entityToRs(entity));
        return pageRs;
    }

    private TodoRs entityToRs(TodoEntity entity){
        TodoRs response = TodoRs.builder().build();
        BeanUtils.copyProperties(entity, response);
        return response;
    }
}
