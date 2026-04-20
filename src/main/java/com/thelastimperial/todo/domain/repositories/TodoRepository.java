package com.thelastimperial.todo.domain.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.thelastimperial.todo.domain.entities.TodoEntity;

@Repository
public interface TodoRepository extends CrudRepository<TodoEntity, Long>, JpaRepository<TodoEntity, Long>{
    public Page<TodoEntity> findByState(String state, Pageable pageable);
}
