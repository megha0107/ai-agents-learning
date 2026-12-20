/** Generated with AGENTS.md rules – Megha's AI learning repo */
package com.megha.todo.service;

import com.megha.todo.model.Todo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TodoServiceTest {
    private TodoService todoService;

    @BeforeEach
    void setUp() {
        todoService = new TodoService();
    }

    @Test
    @DisplayName("Find all returns every created todo")
    void findAll_whenTodosExist_returnsAllTodos() {
        Todo first = todoService.create(new Todo(null, "First", false));
        Todo second = todoService.create(new Todo(null, "Second", true));

        List<Todo> result = todoService.findAll();

        assertEquals(2, result.size());
        assertTrue(result.contains(first));
        assertTrue(result.contains(second));
    }

    @Test
    @DisplayName("Find all returns an empty list when no todos exist")
    void findAll_whenNoTodosExist_returnsEmptyList() {
        assertTrue(todoService.findAll().isEmpty());
    }

    @Test
    @DisplayName("Find all returns a snapshot that does not change after deletion")
    void findAll_whenTodoIsDeletedLater_returnsOriginalSnapshot() {
        Todo created = todoService.create(new Todo(null, "Snapshot", false));
        List<Todo> snapshot = todoService.findAll();

        todoService.delete(created.getId());

        assertEquals(1, snapshot.size());
        assertTrue(snapshot.contains(created));
        assertTrue(todoService.findAll().isEmpty());
    }

    @Test
    @DisplayName("Find by ID returns the todo that exists")
    void findById_whenIdExists_returnsTodo() {
        Todo created = todoService.create(new Todo(null, "Existing", false));

        Optional<Todo> result = todoService.findById(created.getId());

        assertTrue(result.isPresent());
        assertEquals(created, result.orElseThrow());
    }

    @Test
    @DisplayName("Find by ID rejects a null ID")
    void findById_whenIdIsNull_throwsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> todoService.findById(null));
    }

    @Test
    @DisplayName("Find by ID returns empty when the todo is missing")
    void findById_whenIdDoesNotExist_returnsEmptyOptional() {
        assertTrue(todoService.findById(999L).isEmpty());
    }

    @Test
    @DisplayName("Create stores a todo and assigns an incremented ID")
    void create_whenTodoProvided_returnsCreatedTodo() {
        Todo first = todoService.create(new Todo(null, "First", false));
        Todo second = todoService.create(new Todo(null, "Second", true));

        assertEquals(1L, first.getId());
        assertEquals("First", first.getTitle());
        assertFalse(first.isDone());
        assertNotNull(todoService.findById(first.getId()));
        assertEquals(2L, second.getId());
        assertEquals("Second", second.getTitle());
        assertTrue(second.isDone());
    }

    @Test
    @DisplayName("Create rejects a null todo")
    void create_whenTodoIsNull_throwsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> todoService.create(null));
    }

    @Test
    @DisplayName("Update changes fields and preserves the ID")
    void update_whenIdExists_returnsUpdatedTodo() {
        Todo created = todoService.create(new Todo(null, "Old", false));

        Optional<Todo> result = todoService.update(
                created.getId(), new Todo(null, "New", true));

        assertTrue(result.isPresent());
        Todo updated = result.orElseThrow();
        assertEquals(created.getId(), updated.getId());
        assertEquals("New", updated.getTitle());
        assertTrue(updated.isDone());
    }

    @Test
    @DisplayName("Update returns empty when the todo is missing")
    void update_whenIdDoesNotExist_returnsEmptyOptional() {
        assertTrue(todoService.update(
                999L, new Todo(null, "Missing", false)).isEmpty());
    }

    @Test
    @DisplayName("Update rejects a null todo")
    void update_whenTodoIsNullAndIdExists_throwsNullPointerException() {
        Todo created = todoService.create(new Todo(null, "Existing", false));

        assertThrows(NullPointerException.class,
                () -> todoService.update(created.getId(), null));
    }

    @Test
    @DisplayName("Delete removes an existing todo")
    void delete_whenIdExists_removesTodoAndReturnsTrue() {
        Todo created = todoService.create(new Todo(null, "Remove", false));

        boolean result = todoService.delete(created.getId());

        assertTrue(result);
        assertTrue(todoService.findById(created.getId()).isEmpty());
    }

    @Test
    @DisplayName("Delete rejects a missing todo")
    void delete_whenIdDoesNotExist_returnsFalse() {
        assertFalse(todoService.delete(999L));
    }
}
