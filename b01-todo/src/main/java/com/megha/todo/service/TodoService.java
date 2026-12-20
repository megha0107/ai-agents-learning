package com.megha.todo.service;

import com.megha.todo.model.Todo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TodoService {
    private final ConcurrentMap<Long, Todo> todos = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Todo> findAll() {
        return new ArrayList<>(todos.values());
    }

    public Optional<Todo> findById(Long id) {
        return Optional.ofNullable(todos.get(id));
    }

    public Todo create(Todo todo) {
        Todo created = new Todo(nextId.getAndIncrement(), todo.getTitle(), todo.isDone());
        todos.put(created.getId(), created);
        return created;
    }

    public Optional<Todo> update(Long id, Todo todo) {
        if (!todos.containsKey(id)) {
            return Optional.empty();
        }

        Todo updated = new Todo(id, todo.getTitle(), todo.isDone());
        todos.put(id, updated);
        return Optional.of(updated);
    }

    public boolean delete(Long id) {
        return todos.remove(id) != null;
    }
}
